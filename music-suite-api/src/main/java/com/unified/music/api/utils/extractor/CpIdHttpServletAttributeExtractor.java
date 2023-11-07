package com.unified.music.api.utils.extractor;

import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.unified.music.api.constants.MusicSuiteConstants;

@Component
public class CpIdHttpServletAttributeExtractor {
	
	@Autowired
	HttpServletRequest httpServletRequest;

	public Integer retrieveCpIdFromHttpServlet() {
		if (MusicSuiteConstants.FILTER_ARTIST_BY_CPID > 0) {
			return httpServletRequest.getAttribute("_cpId") == null ? null: ((Long)httpServletRequest.getAttribute("_cpId")).intValue();
		}
		return null;
	}
}
