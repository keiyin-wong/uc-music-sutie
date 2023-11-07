package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.servicepackage.ServicePackage;
import com.unified.music.entities.servicepackage.ServicePackageExtension;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ServicePackageMapper {

    public ServicePackage getServicePackageById(@Param("id") long id) throws SQLException;
   
    public List<ServicePackageExtension> getServicePackageExtensionByServicePackageId(
    		@Param("servicePackageId") int servicePackageId) throws SQLException;
    
    public ServicePackageExtension getServicePackageExtensionByServicePackageIdAndProperty(
    		@Param("servicePackageId") int servicePackageId, 
    		@Param("property") String property) throws SQLException;

    public List<ServicePackage> getAllServicePackages() throws SQLException;
}
