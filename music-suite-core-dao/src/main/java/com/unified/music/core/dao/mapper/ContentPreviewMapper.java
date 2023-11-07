package com.unified.music.core.dao.mapper;

import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentPreview;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ContentPreviewMapper {
	
	public ContentPreview getById(@Param("id") long id) throws SQLException;
	
	public ContentPreview getByContentIdAndChannelId(@Param("contentId") long contentId, @Param("channelId") Long channelId) throws SQLException;
    
    public List<ContentPreview> getByContentId(@Param("contentId") long contentId) throws SQLException;
    
    public int insertByContent(Content content) throws SQLException;
    
    public int insert(@Param("contentId") Long contentId, @Param("file") String file, @Param("channelId") Long channelId) throws SQLException;

    public int deleteByContentId(@Param("contentId") long contentId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
