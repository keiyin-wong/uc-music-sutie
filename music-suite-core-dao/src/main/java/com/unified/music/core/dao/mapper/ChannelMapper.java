package com.unified.music.core.dao.mapper;

import com.unified.music.entities.channel.Channel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ChannelMapper {
	
	public List<Channel> getFiltered(
			@Param("showOnly") Boolean showOnly,
			@Param("limit") Integer limit, 
			@Param("offset") Integer offset
			) throws SQLException;

    public List<Channel> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public List<Channel> getByParentChannelId(@Param("parentChannelId") long parentChannelId, @Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;
    
    public int countFiltered(
    		@Param("showOnly") boolean showOnly
    		) throws SQLException;

    public int countAll() throws SQLException;

    public int countByParentChannelId(@Param("parentChannelId") long parentChannelId) throws SQLException;

    public Channel getById(@Param("id") long id) throws SQLException;
    
    public Channel getByIdWithCache(@Param("id") long id) throws SQLException;

    public Channel getByCode(@Param("code") String code) throws SQLException;
    
    public Channel getByCodeWithCache(@Param("code") String code) throws SQLException;

    public int insert(Channel channel) throws SQLException;

    public int update(Channel channel) throws SQLException;

    public int enableOrDisable(Channel channel) throws SQLException;

    public Channel getByName(@Param("name") String name) throws SQLException;
}
