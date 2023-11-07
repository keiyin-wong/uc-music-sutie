package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.curatedlist.CuratedListOfBundles;
import com.unified.music.entities.recordlabel.RecordLabel;

@Mapper
public interface CuratedListOfBundlesMapper {
	
	public long getNextId() throws SQLException;
	
	public List<CuratedListOfBundles> getFiltered(
			@Param("show") Boolean show,
			@Param("keyword") String keyword,
			@Param("limit") Integer limit,
			@Param("offset") Integer offset
			) throws SQLException;
	
	public int countFiltered(
			@Param("show") Boolean show,
			@Param("keyword") String keyword
			) throws SQLException;
	
	public CuratedListOfBundles getById(@Param("id") Long id) throws SQLException;
	
	public List<CuratedListOfBundles> getByBundleId(@Param("bundleId") Long bundleId) throws SQLException;
	
	public int updateLastModified(@Param("lastModifiedBy") String lastModifiedBy) throws SQLException;
	
	public int toggleOnOffShelf(CuratedListOfBundles curatedListOfBundles) throws SQLException;
	
	public int insert(CuratedListOfBundles curatedListOfBundles) throws SQLException;
}
