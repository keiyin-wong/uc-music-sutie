package com.unified.music.api.resources;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.websocket.server.PathParam;
import javax.ws.rs.BeanParam;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;
import org.springframework.stereotype.Component;
import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.album.AlbumResponseBuilder;
import com.unified.music.api.responsebuilder.artist.ArtistResponseBuilder;
import com.unified.music.api.responsebuilder.content.ContentResponseBuilder;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.ArtistMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.search.SearchLists;
import org.apache.commons.lang3.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

@Component
@Path("search")
@Api(value = "Search Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class SearchListsResource {
	
	@Autowired
	private ContentMapper contentMapper;
	
	@Autowired
	private AlbumMapper albumMapper;
	
	@Autowired
	private ArtistMapper artistMapper;
	
    @Autowired
    private ContentResponseBuilder contentResponseBuilder;
    
    @Autowired
    private ArtistResponseBuilder artistResponseBuilder;
    
    @Autowired
    private AlbumResponseBuilder albumResponseBuilder;
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@GET
	@Path("/keyword")
	public ApiResponse<SearchLists> getByKeyword(
			@ApiParam(required = true)
			@HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
			@BeanParam PaginationBeanParam paginationBeanParam,
			@ApiParam(required = false, value = "Search content, album, artist based on keyword")
			@QueryParam("keyword") String keyword,
			@ApiParam(required = false)
			@QueryParam("languageId") Long languageId,
			@ApiParam(required = false, defaultValue = "false", value = "if the result shall only show published content.")
			@QueryParam("publishedContentOnly") @DefaultValue(value="false") boolean publishedContentOnly
			) throws Exception {
		
		// Filter the search based on "languageId" that's passed in
		// Filter the search based on "publishedContentOnly" that's passed in
		logger.info("Start method: {}. {}",
				new Object() {}.getClass().getEnclosingMethod().getName(),
				StringUtils.join(Arrays.asList(
						paginationBeanParam.toString(),
						"keyword="+keyword+
						", languageId="+languageId+
						", publishedContentOnly="+publishedContentOnly
						))
				);
		
		if (keyword == null || StringUtils.isBlank(keyword)) {
			keyword = null;
		}
		
		ApiResponse<SearchLists> response = new ApiResponse<>();
	    
	    List<Content> contentList = contentMapper.getContentsByKeyword(publishedContentOnly, languageId, keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
	    List<Artist> artistList = artistMapper.getArtistsByKeyword(publishedContentOnly, languageId, keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
	    List<Album> albumList = albumMapper.getAlbumsByKeyword(publishedContentOnly, languageId, keyword, paginationBeanParam.getLimit(), paginationBeanParam.getOffset());

		SearchLists searchLists = new SearchLists();
		searchLists.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
		
		// Set totalRecords with the longest list
		if (contentList.size() >= artistList.size() && contentList.size() >= albumList.size()) {
			searchLists.setTotalRecords(contentList.size());
		} else if (artistList.size() >= contentList.size() && artistList.size() >= albumList.size()) {
			searchLists.setTotalRecords(artistList.size());
		} else if (albumList.size() >= contentList.size() && albumList.size() >= artistList.size()) {
			searchLists.setTotalRecords(albumList.size());
		}
		
		searchLists.setPageSize(paginationBeanParam.getPageSize() == null ? searchLists.getTotalRecords() : paginationBeanParam.getPageSize());
		searchLists.setTotalPages(searchLists.getPageSize() == null ? 1 : (int)Math.ceil(searchLists.getTotalRecords() / (double) searchLists.getPageSize()));
		
		
		searchLists.setContentList(contentList.stream().map(c -> {
            try {
                return contentResponseBuilder.build(c);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
		
		
		searchLists.setArtistList(artistList.stream().map(a -> {
            try {
                return artistResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
		
		
		searchLists.setAlbumList(albumList.stream().map(a -> {
            try {
                return albumResponseBuilder.build(a);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
        }).collect(Collectors.toList()));
		
		response.setData(searchLists);
		return response;
	} 
}
