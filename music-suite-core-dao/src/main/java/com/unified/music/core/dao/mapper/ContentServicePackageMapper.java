package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import com.unified.music.entities.content.ContentServicePackage;

public interface ContentServicePackageMapper {
	
	public List<ContentServicePackage> getAllByContentServicePackage() throws SQLException;

}
