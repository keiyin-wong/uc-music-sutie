package com.unified.music.core.dao.mapper;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.recordlabel.RecordLabel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface AlbumMapper {

    public long getNextId() throws SQLException;

    public List<Album> getAll(
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword, 
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("albumIdsToExclude") List<Long> albumIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset) throws SQLException;
    
    public List<Album> getAllByLanguageId(
    		@Param("languageId") Long languageId, 
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword, 
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("albumIdsToExclude") List<Long> albumIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset) throws SQLException;

    public List<Album> getByRecordLabelId(@Param("recordLabelId") long recordLabelId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Album> getByArtistId(
    		@Param("artistId") long artistId, 
    		@Param("publishedContentOnly") Boolean publishedContentOnly,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset) throws SQLException;

    public List<Album> getByGenreId(@Param("genreId") long genreId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Album> getByTagId(@Param("tagId") long tagId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Album> getFiltered(
    		@Param("keyword") String keyword,
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("orderedOnly") Boolean orderedOnly,
    		@Param("orderByDisplayPosition") Boolean orderByDisplayPosition,
    		@Param("realTimeSearch") boolean realTimeSearch,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("limit") Integer limit,
    		@Param("offset") Integer offset) throws SQLException;
    
    public List<Album> getAlbumsByKeyword(
    		@Param("publishedContentOnly") Boolean publishedContentOnly, 
    		@Param("languageId") Long languageId,
    		@Param("keyword") String keyword, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset) throws SQLException;
    
    public int countAll(
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword,
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("albumIdsToExclude") List<Long> albumIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId
    		) throws SQLException;
    
    public int countAllByLanguageId(
    		@Param("languageId") Long languageId, 
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword,
    		@Param("publishedContentOnly") boolean publishedContentOnly,
    		@Param("albumIdsToExclude") List<Long> albumIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId
    		) throws SQLException;

    public int countByRecordLabelId(@Param("recordLabelId") long recordLabelId) throws SQLException;

    public int countByArtistId(
    		@Param("artistId") long artistId,
    		@Param("publishedContentOnly") Boolean publishedContentOnly) throws SQLException;

    public int countByGenreId(@Param("genreId") long genreId) throws SQLException;

    public int countByTagId(@Param("tagId") long tagId) throws SQLException;
    
    public int countFiltered(
    		@Param("keyword") String keyword, 
    		@Param("publishedContentOnly") Boolean publishedContentOnly, 
    		@Param("orderedOnly") Boolean orderedOnly,
    		@Param("realTimeSearch") boolean realTimeSearch, 
            @Param("contentProviderId") Integer contentProviderId) throws SQLException;
    
    public int countAlbumsByKeyword(@Param("keyword") String keyword) throws SQLException;
    
    public int countByNameArtistAndExcludeId(@Param("name") String name, @Param("artistId") Long artistId, @Param("excludeId") Long excludeId ) throws SQLException;
    
    public int countByNameAndExcludeId(@Param("name") String name, @Param("excludeId") Long excludeId ) throws SQLException;

    public Album getById(@Param("id") long id) throws SQLException;

    public List<Album> getByName(@Param("name") String name) throws SQLException;
    
    public Album getByUpcCode(@Param("upcCode") String upcCode) throws SQLException;

    public int insert(Album album) throws SQLException;

    public int update(Album album) throws SQLException;

    public int reorder(Album album) throws SQLException;

    public int unassignRecordLabel(RecordLabel recordLabel) throws SQLException;

    public int resetDisplayPositionAll() throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
