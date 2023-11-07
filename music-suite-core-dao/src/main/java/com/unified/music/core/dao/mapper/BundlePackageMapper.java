package com.unified.music.core.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import com.unified.music.entities.bundle.BundlePackage;

public interface BundlePackageMapper {
	
	public List<BundlePackage> getAllByBundlePackage() throws SQLException;

}