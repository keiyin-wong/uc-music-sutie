package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.entities.Picture;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundlePictures;

@Mapper
public interface BundlePictureMapper {

	public Picture getByBundleId(
			@Param("id") long id
			) throws SQLException;
	
	public List<BundlePictures> getByBundleIdAndPictureType(
			@Param("id") long id, 
			@Param("pictureType") short pictureType
			) throws SQLException;
	
	public int insertByBundle(Bundle bundle) throws SQLException;
	
	public int deleteByBundleId(
			@Param("bundleId") long bundleId
			) throws SQLException;
	
	public int deleteByBundleIdAndPictureType(
			@Param("bundleId") long bundleId, 
			@Param("pictureType") Picture.PictureType pictureType
			) throws SQLException;
}
