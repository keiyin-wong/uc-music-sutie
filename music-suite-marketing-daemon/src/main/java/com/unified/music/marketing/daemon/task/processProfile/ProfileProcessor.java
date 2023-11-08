package com.unified.music.marketing.daemon.task.processProfile;

import javax.script.Bindings;

import org.apache.log4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

import com.unified.music.marketing.daemon.DaemonMapper;
import com.unified.music.marketing.daemon.groovy.GroovyScriptLoader;


public class ProfileProcessor implements ItemProcessor<FieldSet, ExtractedRequest>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	@Qualifier(value="daemonMapper")
	private DaemonMapper daemonMapper;
	
	@Autowired
	private GroovyScriptLoader scriptLoader;
	
	private String mode;
	
	@Override
	public ExtractedRequest process(FieldSet fieldSet) throws Exception {
		ExtractedRequest request = null;
		try{
			request = this.extractRequest(fieldSet);
		}catch(Exception e){
			logger.warn("Error while extract record from fieldSet: {}", fieldSet, e);
		}
		
		return request;
		
	}
	
	/**
	 * 
	 * @param fieldSet
	 * @return extractedRequest when criteria matched, NULL when no valid request shall be extracted
	 */
	private ExtractedRequest extractRequest(FieldSet fieldSet) throws Exception{
		//
	 	// Celcom DSAA increment file:
		//
    	// billing_subscriber_id|msisdn|status|service_type|subscriber_type|pay_type|brand|product_id|product_name|customer_nationality|race|date_of_birth|gender|customer_city|customer_state|customer_postal|customer_id_type|citizenship|activation_date|activation_type|activation_mnp_operator|disconnection_date|disconnection_type|disconnection_reason|churn_mnp_operator
		// 216583201025082365|0197448556|ACTIVE|PREPAID|CELCOM CUSTOMER|PREPAID|XPAX|225129|CELCOM XPAX|UNKNOWN|OTHERS|2000-08-10 00:00:00|NA|NA|UNKNOWN|83400|NEW NRIC|Citizen|2016-01-20 21:39:52|NEW|UNKNOWN|NULL|UNKNOWN|UNKNOWN|UNKNOWN
		//
		
		scriptLoader.reloadGroovyScript();
		Bindings binding = scriptLoader.createBindings();
		
		MDC.put("msisdn", fieldSet.readString("msisdn"));
		binding.put("logger", logger);
		binding.put("fieldSet", fieldSet);
		binding.put("daemonMapper", daemonMapper);

		ExtractedRequest request = null;
		if("bundle".equals(this.mode)){
			request = (ExtractedRequest) scriptLoader.getScriptBundle().eval(binding);
		}else{
			request = (ExtractedRequest) scriptLoader.getScript().eval(binding);
		}
		
		if(request != null){
			logger.info("Record extracted : {}", request);
		}
		MDC.clear();

		return request;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}
	
}
