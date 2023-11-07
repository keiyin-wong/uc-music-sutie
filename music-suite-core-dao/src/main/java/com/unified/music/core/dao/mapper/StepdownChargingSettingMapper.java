package com.unified.music.core.dao.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface StepdownChargingSettingMapper {


	/**
	 * 
	 * For immediate stepdown
	 * 
	 * @param actionCode
	 * @param priceId
	 * @param threshold
	 * @return
	 * @throws SQLException
	 */
    public List<StepdownChargingSetting> getAllByActionCodePriceIdAndMaxThreshold(
    		@Param("actionCode") Integer actionCode, 
    		@Param("priceId") Integer priceId,
    		@Param("threshold") Integer threshold) throws SQLException;
    
    /**
     * 
     * For next day stepdown
     * 
     * @param actionCode
     * @param priceId
     * @param threshold
     * @return
     * @throws SQLException
     */
    public StepdownChargingSetting getClosestByActionCodePriceIdAndMaxThreshold(
    		@Param("actionCode") Integer actionCode, 
    		@Param("priceId") Integer priceId,
    		@Param("threshold") Integer threshold) throws SQLException;



}
