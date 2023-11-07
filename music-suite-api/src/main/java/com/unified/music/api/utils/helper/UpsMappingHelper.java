package com.unified.music.api.utils.helper;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.entities.systemconstants.SystemConstants;
import com.unified.music.profile.dao.mapper.ProfileDAO;

/**
 * UPS mapping related utilities
 * @author ym_low
 *
 */
@Component
public class UpsMappingHelper {
	
	private static Logger logger = LoggerFactory.getLogger(UpsMappingHelper.class);
	
	private static ProfileDAO profileDAO;
	
	private UpsMappingHelper() {
	}
	
	@Autowired
	public void setProfileDAO(ProfileDAO profileDAO) {
		UpsMappingHelper.profileDAO = profileDAO;
	}
	
	private static final String CONSTANT_NAME = "UPS_CHANNEL_ID_TO_MS_CHANNEL_NAME";
	
	private static int upsDefaultChannelId;
	
	@Value("${ups-rest.default.channel-id}")
    public void setUpsDefaultChannelId(int injectUpsDefaultChannelId){
		upsDefaultChannelId = injectUpsDefaultChannelId;
    }
	
	// CHANNEL RELATED
	
	public static int getByChannelId(Integer channelId) throws SQLException {
		if(channelId == null) {
			logger.info("ChannelId null: {}. Using default channelId: {}", channelId, upsDefaultChannelId);
			return upsDefaultChannelId;
		}
		String channelCode = MusicSuiteConstants.CHANNEL_ID_TO_CODE_MAP.get(channelId.longValue());
		if(channelCode == null) {
			logger.info("Invalid channelId: {}. Using default channelId: {}", channelId, upsDefaultChannelId);
			return upsDefaultChannelId;
		}
		return getByChannelCode(channelCode);
	}
	
	public static int getByChannelCode(String channelCode) throws SQLException {
		if(channelCode == null || channelCode.isEmpty()) {
			logger.info("Blank channelCode: {}. Using default channelId: {}", channelCode, upsDefaultChannelId);
			return upsDefaultChannelId;
		}
		// System constants has multiple mappings for MUSIC-API, choose API - 14
		if(channelCode.equals("MUSIC-API")) {
			return 14;
		}
		List<SystemConstants> filtered = profileDAO.getSystemConstantsMapper().getSystemConstantsByConstantName(CONSTANT_NAME).stream()
			.filter(s -> channelCode.equals(s.getConstantValue())).collect(Collectors.toList());
		if(filtered.size() == 1) {
			int mappedChannelId = Integer.parseInt(filtered.get(0).getConstantKey());
			logger.info("Mapping current channel:{} to UPS channel Id: {}", channelCode, mappedChannelId);
			return mappedChannelId;
		}
		logger.info("Invalid channelCode: {}, filtered: {}. Using default channelId: {}", channelCode, filtered, upsDefaultChannelId);
		return upsDefaultChannelId;
	}
	
	// ACTION CODE RELATED
	
    public static int mapActionCode(int actionCode) {
    	return 	MusicSuiteConstants.ACTION_CODE_TO_UPS_BASE_NUMBER + actionCode;
    }
}
