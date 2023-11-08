package com.unified.music.marketing.daemon.task.downloadInvitation;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.annotation.PostConstruct;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.MDC;
import org.codehaus.groovy.control.CompilationFailedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.music.daemon.services.ApiServices;

import groovy.lang.Writable;
import groovy.text.SimpleTemplateEngine;
import groovy.text.Template;

public class DownloadInvitationWriter implements ItemWriter<DownloadInvitation>{
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private ApiServices apiServices;
	
	private String invitationMsgTemplate;
	
	private SimpleTemplateEngine templateEngine;
	private Template template;
	
	@PostConstruct
	public void init() throws CompilationFailedException, ClassNotFoundException, IOException{
		File msgTemplateFile = new File("scripts/msg_template.txt");
		this.invitationMsgTemplate = FileUtils.readFileToString(msgTemplateFile, "UTF-8");
		
		this.templateEngine = new SimpleTemplateEngine();
		this.template = templateEngine.createTemplate(invitationMsgTemplate);
	}

	@Override
	public void write(List<? extends DownloadInvitation> downloadInvitationList) throws Exception {
		
		for (DownloadInvitation downloadInvitation : downloadInvitationList) {
			final String referenceId = UUID.randomUUID().toString();
			MDC.put("refId", referenceId);
			MDC.put("msisdn", downloadInvitation.getMsisdn());
			
			Map<String, Object> templatePara = new HashMap<>();
			templatePara.put("params", downloadInvitation);
			Writable output = template.make(templatePara);
			
			String invitationMsg = output.toString();
			if(invitationMsg != null){
				invitationMsg = invitationMsg.trim();
			}
			
			String responseCode = 
					apiServices.sendDownloadInvitation(referenceId, referenceId, downloadInvitation.getMsisdn(), invitationMsg);
			
			
			logger.info("Batch invitation of contentId: {}, msisdn: {}, msg: {}, returned response code: {}", 
					downloadInvitation.getContentId(), downloadInvitation.getMsisdn(), invitationMsg, responseCode);
			MDC.clear();
		}
		
	}

}
