package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentAlbum;

@Mapper
public interface ContentAlbumMapper {
	
	public ContentAlbum getByContentIdAndAlbumId(@Param("contentId") long contentId, @Param("albumId") long albumId, @Param("orderByDisplayPosition") Boolean orderByDisplayPosition) throws SQLException;
	
	public List<ContentAlbum> getByAlbumId(@Param("albumId") long albumId) throws SQLException;
	
	public List<ContentAlbum> getByContentId(@Param("contentId") long contentId) throws SQLException;
	
	public int insert(
			@Param("contentId") long contentId, 
			@Param("albumId") long albumId, 
			@Param("displayPosition") Long displayPosition,
			@Param("displayPositionForContent") Long displayPositionForContent
			) throws SQLException;
	
    public int insertByContent(Content content) throws SQLException;
    
    public int resetDisplayPositionAll(@Param("albumId") long albumId) throws SQLException;
    
    public int reorder(ContentAlbum contentAlbum) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;
    
    public int deleteByContentIdAndAlbumId(@Param("contentId") long contentId, @Param("albumId") long albumId) throws SQLException;

    public int deleteByAlbumId(@Param("albumId") long albumId) throws SQLException;
    
    public int deleteByAlbumIdAndNullDisplayPosition(@Param("albumId") long albumId) throws SQLException;
}
