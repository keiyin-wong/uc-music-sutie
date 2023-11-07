package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentForDuplicateCheck;
import com.unified.music.entities.content.FlatContent;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentMapper {

	/**
	 * Remove at test and DO NOT use it due concurrency issues caused. Try to remove other getNextId too.
	 * <br>If working at test, please rework it using in-memory like H2 for fast tests.
	 * @return
	 * @throws SQLException
	 */
	@Deprecated
    public long getNextId() throws SQLException;

    public List<Content> getAll(
    		@Param("publishedContentOnly") boolean publishedContentOnly, 
    		@Param("recommendedOnly") boolean recommendedOnly,
    		@Param("offShelfOnly") boolean offShelfOnly,
    		@Param("contentProviderId") Integer contentProviderId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public List<Content> getOrderedByApprovedDate(
    		@Param("contentProviderId")Integer contentProviderId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public List<Content> getByRecordLabelId(
    		@Param("recordLabelId") long recordLabelId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset) throws SQLException;

    public List<Content> getFiltered(
    		@Param("approvalStatus") Content.ApprovalStatus approvalStatus,
    		@Param("serviceIds") List<Long> serviceIds, 
    		@Param("keyword") String keyword, 
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("contentIdsToExclude") List<Long> contentIdsToExclude,
    		@Param("realTimeSearch") boolean realTimeSearch,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("recordLabelId") Integer recordLabelId,
    		@Param("recommendedOnly") boolean recommendedOnly,
    		@Param("offShelfOnly") boolean offShelfOnly,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public List<Content> getByContentProviderId(@Param("contentProviderId") long contentProviderId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Content> getByAlbumId(
    		@Param("publishedContentOnly") boolean publishedContentOnly, 
    		@Param("recommendedOnly") boolean recommendedOnly,
    		@Param("offShelfOnly") boolean offShelfOnly,
    		@Param("albumId") long albumId, 
    		@Param("orderByDisplayPosition") Boolean orderByDisplayPosition, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public List<Content> getByAlbumIdForPlayback(
    		@Param("publishedContentOnly") boolean publishedContentOnly, 
    		@Param("albumId") long albumId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public List<Content> getByArtistId(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("recommendedOnly") boolean recommendedOnly, @Param("offShelfOnly") boolean offShelfOnly, @Param("artistId") long artistId, @Param("orderByDisplayPosition") Boolean orderByDisplayPosition, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Content> getByGenreId(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("recommendedOnly") boolean recommendedOnly, @Param("offShelfOnly") boolean offShelfOnly, @Param("languageId") Long languageId, @Param("genreId") long genreId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Content> getByTagId(@Param("tagId") long tagId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<Content> getContentsByKeyword(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("languageId") Long languageId, @Param("keyword") String keyword, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<Content> getByServiceIds(@Param("serviceIds") List<Long> serviceIds, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<ContentForDuplicateCheck> getContentForDuplicateCheckByContentName(@Param("name") String name) throws SQLException;
    
    public int countAll(
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("recommendedOnly") boolean recommendedOnly,
    		@Param("offShelfOnly") boolean offShelfOnly,
    		@Param("contentProviderId")Integer contentProviderId
    		) throws SQLException;
    
    public int countByRecordLabelId(@Param("recordLabelId") long recordLabelId) throws SQLException;

    public int countFiltered(
    		@Param("approvalStatus") Content.ApprovalStatus approvalStatus, 
    		@Param("serviceIds") List<Long> serviceIds, 
    		@Param("keyword") String keyword, 
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("contentIdsToExclude") List<Long> contentIdsToExclude,
    		@Param("realTimeSearch") boolean realTimeSearch,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("recordLabelId") Integer recordLabelId,
    		@Param("recommendedOnly") boolean recommendedOnly,
    		@Param("offShelfOnly") boolean offShelfOnly
    		) throws SQLException;

    public int countByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

    public int countByAlbumId(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("recommendedOnly") boolean recommendedOnly, @Param("offShelfOnly") boolean offShelfOnly, @Param("albumId") long albumId) throws SQLException;

    public int countByArtistId(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("recommendedOnly") boolean recommendedOnly, @Param("offShelfOnly") boolean offShelfOnly, @Param("artistId") long artistId) throws SQLException;

    public int countByGenreId(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("recommendedOnly") boolean recommendedOnly, @Param("offShelfOnly") boolean offShelfOnly, @Param("languageId") Long languageId, @Param("genreId") long genreId) throws SQLException;

    public int countByTagId(@Param("tagId") long tagId) throws SQLException;
    
    public int countByServiceId(@Param("serviceId") List<Long> serviceId) throws SQLException;
    
    public int countEditedContent(@Param("id") long id) throws SQLException;
    
    public int countContent(@Param("id") long id) throws SQLException;
    
    public int countContentsByKeyword(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("languageId") Long languageId, @Param("keyword") String keyword) throws SQLException;

    public Content getById(@Param("id") long id) throws SQLException;
    
    public Content getApprovedOnlyById(@Param("id") long id) throws SQLException;
    
    public String getEditedContentVersion(
    		@Param("id") long id,
    		@Param("approvalStatus") Integer approvalStatus
    		) throws SQLException;
    
    public String getLatestVersion(@Param("id") long id) throws SQLException;
    
    public Content getByIdAndVersion(@Param("id") long id, @Param("version") Integer version) throws SQLException;

    public Content getByName(@Param("name") String name) throws SQLException;

    public int insert(Content content) throws SQLException;
    
    public int insertEditedContent(Content content) throws SQLException;

    public int update(Content content) throws SQLException;
    
    public int updateToPending(Content content) throws SQLException;

    public int reorder(Content content) throws SQLException;

    public int approve(Content content) throws SQLException;

    public int reject(Content content) throws SQLException;
    
    public int approvedAndEdited(@Param("id") long id, @Param("version") Integer version) throws SQLException;
    
    public int approvedAfterEdited(Content content) throws SQLException;
    
    public int approvedAndArchive(@Param("id") long id) throws SQLException;
    
    public int archive(@Param("id") long id, @Param("version") Integer version) throws SQLException;

    public int resetDisplayPositionAll() throws SQLException;
    
    public int offShelf(@Param("id") long id, @Param("username") String username) throws SQLException;
    
    public int onShelf(@Param("id") long id, @Param("username") String username) throws SQLException;
    
    public int transferMusicLabel(@Param("id") long id, @Param("newRecordLabelId") long newRecordLabelId, @Param("username") String username) throws SQLException;
    
    public int updateDownloadCounter(@Param("id") long id) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;
    
    public int deleteByIdAndApprovalStatus(@Param("id") long id, @Param("approvalStatus") int approvalStatus) throws SQLException;

    public int deleteByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

	public int archive(List<Content> selectedContentByIds);
	
	public String getContentEarliestCreatedDate(@Param("id") long id) throws SQLException;

	public int rejectCopy(Content content) throws SQLException;
	
	public int countByUnusedApprovalStatuses(
			@Param("contentProviderId") Integer contentProviderId,
			@Param("approvalStatus") int approvalStatus
			) throws SQLException;
	
	public List<Content> getByListOfIds(@Param("contentIds") List<Long> contentIds) throws SQLException;
	
	public Long getNewNextId(@Param("contentIdMin") long contentIdMin, @Param("contentIdMax") long contentIdMax) throws SQLException;
	
	public int isRangeIdAvailable(@Param("contentIdMin") long contentIdMin, @Param("contentIdMax") long contentIdMax) throws SQLException;
	
	public List<Long> getIdListByContentProviderIdAndIdRange(@Param("contentProviderId") long contentProviderId, @Param("contentIdMin") long contentIdMin, @Param("contentIdMax") long contentIdMax) throws SQLException;
	
	public List<FlatContent> getFlattenContentByAlbumId(
    		@Param("publishedContentOnly") boolean publishedContentOnly, 
    		@Param("recommendedOnly") boolean recommendedOnly,
    		@Param("offShelfOnly") boolean offShelfOnly,
    		@Param("languageId") Long languageId,
    		@Param("albumId") long albumId, 
    		@Param("serviceId") Integer serviceId,
    		@Param("orderByDisplayPosition") Boolean orderByDisplayPosition, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
	
	public List<FlatContent> getFlattenContentByGenreId(@Param("publishedContentOnly") boolean publishedContentOnly, @Param("recommendedOnly") boolean recommendedOnly, @Param("offShelfOnly") boolean offShelfOnly, @Param("languageId") Long languageId, @Param("genreId") long genreId, @Param("serviceId") Integer serviceId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

	public FlatContent getFlattenContentById(@Param("id") long id, @Param("serviceId") Integer serviceId) throws SQLException;
}
