package com.unified.music.core.dao.mapper;

import com.unified.music.entities.artist.Artist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ArtistMapper {

    public long getNextId() throws SQLException;

    public List<Artist> getAll(
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword, 
    		@Param("publishedOnly") boolean publishedOnly,
    		@Param("artistIdsToExclude") List<Long> artistIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public List<Artist> getAllByLanguageId(
    		@Param("languageId") Long languageId, 
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword, 
    		@Param("publishedOnly") boolean publishedOnly,
    		@Param("artistIdsToExclude") List<Long> artistIdsToExclude,
    		@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<Artist> getFiltered(
    		@Param("approvalStatus") Artist.ApprovalStatus approvalStatus, 
    		@Param("keyword") String keyword, 
    		@Param("orderedOnly") Boolean orderedOnly, 
    		@Param("orderByDisplayPosition") Boolean orderByDisplayPosition,
    		@Param("publishedOnly") boolean publishedOnly,
    		@Param("realTimeSearch") boolean realTimeSearch,
    		@Param("contentProviderId") Integer contentProviderId,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public List<Artist> getByContentProviderId(@Param("contentProviderId") long contentProviderId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Artist> getByGenreId(@Param("genreId") long genreId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Artist> getByTagId(@Param("tagId") long tagId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public List<Artist> getArtistsByKeyword(@Param("publishedOnly") boolean publishedOnly, @Param("languageId") Long languageId, @Param("keyword") String keyword, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll(
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull, 
    		@Param("keyword") String keyword, 
    		@Param("publishedOnly") boolean publishedOnly,     		
    		@Param("artistIdsToExclude") List<Long> artistIdsToExclude,
    		@Param("contentProviderId") Integer contentProviderId
    		) throws SQLException;
    
    public int countAllByLanguageId(
    		@Param("languageId") Long languageId, 
    		@Param("filterByDisplayPosition") boolean filterByDisplayPosition, 
    		@Param("displayPositionIsNotNull") boolean displayPositionIsNotNull,
    		@Param("keyword") String keyword, 
    		@Param("publishedOnly") boolean publishedOnly,
    		@Param("artistIdsToExclude") List<Long> artistIdsToExclude
    		) throws SQLException;
    
    public int countFiltered(
    		@Param("approvalStatus") Artist.ApprovalStatus approvalStatus, 
    		@Param("keyword") String keyword,
    		@Param("orderedOnly") Boolean orderedOnly, 
    		@Param("publishedOnly") boolean publishedOnly,
    		@Param("realTimeSearch") boolean realTimeSearch,
    		@Param("contentProviderId") Integer contentProviderId) throws SQLException;
    
    public int countByName(
    		@Param("name") String name,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public int countByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

    public int countByGenreId(@Param("genreId") long genreId) throws SQLException;

    public int countByTagId(@Param("tagId") long tagId) throws SQLException;
    
    // TODO Add "languageId"
    public int countArtistsByKeyword(
    		@Param("publishedOnly") boolean publishedOnly, 
    		@Param("keyword") String keyword) throws SQLException;

    public Artist getById(@Param("id") long id) throws SQLException;

    public List<Artist> getByName(
    		@Param("name") String name,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
    
    public Artist getByNameAndContentProviderId(@Param("name") String name, @Param("contentProviderId") Long contentProviderId) throws SQLException;

    public int insert(Artist artist) throws SQLException;

    public int update(Artist artist) throws SQLException;

    public int reorder(Artist artist) throws SQLException;

    public int approve(Artist artist) throws SQLException;

    public int reject(Artist artist) throws SQLException;

    public int resetDisplayPositionAll() throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

    public int deleteByContentProviderId(@Param("contentProviderId") long contentProviderId) throws SQLException;

}
