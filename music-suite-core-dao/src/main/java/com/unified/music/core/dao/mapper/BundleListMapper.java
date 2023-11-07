package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.bundle.BundleList;

@Mapper
public interface BundleListMapper {	
	public List<BundleList> getByCuratedListId(
			@Param("curatedListId") long curatedListId
			) throws SQLException;
//	
//	public int countGetByCuratedListId(
//			@Param("curatedListId") long curatedListId
//			) throws SQLException;
	
	public int insert(BundleList bundleList) throws SQLException;
	
	public int deleteByCuratedBundleListId(@Param("curatedListId") Long curatedListId) throws SQLException;
}
