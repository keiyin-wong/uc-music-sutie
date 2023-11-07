package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.unified.music.actionmapping.ActionMapping;

@Mapper
public interface ActionMappingMapper {
	public ActionMapping getByActionCodeAndServiceId(@Param("actionCode") int actionCode, @Param("serviceId") int serviceId) throws SQLException;
}
