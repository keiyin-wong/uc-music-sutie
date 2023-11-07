package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentArtist;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;

@Mapper
public interface ContentArtistMapper {
	
	public ContentArtist getByContentIdAndArtistId(@Param("contentId") long contentId, @Param("artistId") long artistId, @Param("orderByDisplayPosition") Boolean orderByDisplayPosition) throws SQLException;
	
	public int insert(
			@Param("contentId") long contentId, 
			@Param("artistId") long artistId, 
			@Param("displayPosition") Long displayPosition,
			@Param("displayPositionForContent") Long displayPositionForContent
			) throws SQLException;

    public int insertByContent(Content content) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteByArtistId(@Param("artistId") long artistId) throws SQLException;
    
    public int reorder(ContentArtist contentArtist) throws SQLException;
    
    public int resetDisplayPositionAll(@Param("artistId") long artistId) throws SQLException;
    
    public int deleteByArtistIdAndNullDisplayPosition(@Param("artistId") long artistId) throws SQLException;
    
    public int deleteByContentIdAndArtistId(@Param("contentId") long contentId, @Param("artistId") long artistId) throws SQLException;
}
