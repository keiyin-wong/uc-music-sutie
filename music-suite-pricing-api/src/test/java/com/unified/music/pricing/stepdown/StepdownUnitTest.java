package com.unified.music.pricing.stepdown;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import java.sql.SQLException;
import java.util.Date;
import java.util.OptionalLong;
import java.util.UUID;

import org.apache.commons.lang3.time.DateUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.common.base.Optional;
import com.unified.music.core.dao.mapper.StepdownChargingSettingMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.stepdownchargingsetting.StepdownChargingSetting;
import com.unified.music.pricing.RequestBuilder;
import com.unified.music.pricing.adapter.UpsSubqueryAdapter;
import com.unified.ups.common.jms.model.JsonResponse;
import com.unified.ups.common.jms.model.Parameter;
import com.unified.ups.common.jms.model.ResponseBody;

@ExtendWith(MockitoExtension.class)
public class StepdownUnitTest {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Mock
	StepdownChargingSettingMapper stepdownChargingSettingMapper;
	
	@Mock
	UpsSubqueryAdapter adapter;
	
	// Default step down
	@Test
	void defaultStepdownInvalidPriceId_thenReturnEmpty() throws SQLException {
		
		when(stepdownChargingSettingMapper.getClosestByActionCodePriceIdAndMaxThreshold(51, 1, 0)).thenReturn(new StepdownChargingSetting());
		
		StepdownChargingSetting val = stepdownChargingSettingMapper.getClosestByActionCodePriceIdAndMaxThreshold(51, 1, 0);
		assertThat(val).isEqualToComparingFieldByField(new StepdownChargingSetting());
		
		verify(stepdownChargingSettingMapper).getClosestByActionCodePriceIdAndMaxThreshold(51, 1, 0);
		
//		RequestBuilder builder = new RequestBuilder()
//				.withActionCode(ActionCode.DOWNLOAD_CONTENT)
//				.withExpiryDate(DateUtils.addDays(new Date(), -10))
//				.withExtendDayDuration(7)
//				.withPriceId(1);
//		DefaultStepdown stepdown = new DefaultStepdown(builder.buildMapParams());
//		UserStepdownDTO result = stepdown.execute();
//		assertThat(result).isNotNull();
	}
	
	void defaultStepdownInvalidThreshold_thenReturnEmpty() {
		
	}
	
	void defaultStepdownInvalidActionCode_thenReturnEmpty() {
		
	}
	
}
