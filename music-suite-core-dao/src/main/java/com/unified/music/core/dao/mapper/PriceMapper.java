package com.unified.music.core.dao.mapper;

import com.unified.music.entities.price.Price;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface PriceMapper {

    public long getNextId() throws SQLException;

    public List<Price> getAll(@Param("limit") Integer limit, @Param("offset") Integer offset) throws SQLException;

    public int countAll() throws SQLException;

    public Price getById(@Param("id") long id) throws SQLException;
    
    public List<Price> getByStepdownAndActionCode(@Param("isStepdown") Boolean isStepdown, @Param("actionCode") Long actionCode) throws SQLException;

    public int insert(Price price) throws SQLException;

    public int update(Price price) throws SQLException;

    public int enableOrDisable(Price price) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

}
