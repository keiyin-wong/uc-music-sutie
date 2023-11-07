package com.unified.music.core.dao.mapper;

import com.unified.music.entities.recordlabel.RecordLabel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface RecordLabelMapper {

    public long getNextId() throws SQLException;

    public List<RecordLabel> getAll(
    		@Param("contentProviderId") Integer contentProviderId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;
   
    public List<RecordLabel> getFiltered(
    		@Param("keyword") String keyword, 
    		@Param("contentProviderId") Integer contentProviderId, 
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset
    		) throws SQLException;

    public int countAll(@Param("contentProviderId") Integer contentProviderId) throws SQLException;
    
    public int countFiltered(@Param("keyword") String keyword, @Param("contentProviderId") Integer contentProviderId) throws SQLException;

    public RecordLabel getById(@Param("id") long id) throws SQLException;
    
    public RecordLabel getByBundleId(@Param("bundleId") long bundleId) throws SQLException;

    public RecordLabel getByName(@Param("name") String name) throws SQLException;

    public int insert(RecordLabel recordLabel) throws SQLException;

    public int update(RecordLabel recordLabel) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
