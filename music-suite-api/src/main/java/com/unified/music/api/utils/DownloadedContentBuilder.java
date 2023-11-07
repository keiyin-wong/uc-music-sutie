package com.unified.music.api.utils;

import java.util.Date;

import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentService;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.service.Service;

public class DownloadedContentBuilder {
	
	private final DownloadedContent downloadedContent;
	
	private DownloadedContentBuilder(Builder builder) {
		this.downloadedContent = new DownloadedContent();
        downloadedContent.setProfileMsisdn(builder.msisdn);
        downloadedContent.setGifterMsisdn(builder.gifterMsisdn);
        downloadedContent.getContent().setId(builder.content.getId());
        downloadedContent.setActivationStatus(DownloadedContent.ActivationStatus.ACTIVE);
        downloadedContent.setDownloadDate(new Date());
        downloadedContent.setDownloadChannel(builder.channel != null ? 
        			builder.channel.getCode() : "N/A");

        if(builder.service != null) {
        	downloadedContent.setServiceId(builder.service.getId());
        }
        else if(builder.contentService != null){
        	downloadedContent.setServiceId(builder.contentService.getService().getId());
        }

        if(builder.bundle != null){
            downloadedContent.getBundle().setId(builder.bundle.getId());
            downloadedContent.getDownloadPrice().setId(builder.bundle.getDownloadPrice().getId());
            downloadedContent.setDownloadPriceDescription(builder.bundle.getDownloadPrice().getDescription());
            downloadedContent.setDownloadPriceValue(builder.bundle.isCharged() ?
            		builder.bundle.getDownloadPrice().getValue() : 0);
            downloadedContent.setRenewable(builder.bundle.isRenewable());
            downloadedContent.getRenewalPrice().setId(builder.bundle.getRenewalPrice().getId());
            downloadedContent.setDayLifecycle(builder.bundle.getRenewalDayLifecycle());
        }
        else {
        	downloadedContent.getBundle().setId(null);
            downloadedContent.getDownloadPrice().setId(builder.contentService.getDownloadPrice().getId());
            downloadedContent.setDownloadPriceDescription(builder.contentService.getDownloadPrice().getDescription());
            downloadedContent.setDownloadPriceValue(builder.contentService.isCharged() ?
            		builder.contentService.getDownloadPrice().getValue() : 0);
            downloadedContent.setRenewable(builder.contentService.isRenewable());
            downloadedContent.getRenewalPrice().setId(builder.contentService.getRenewalPrice().getId());
            downloadedContent.setDayLifecycle(builder.contentService.getRenewalDayLifecycle());
        }
    	downloadedContent.setReminderDate(builder.reminderDate);
        downloadedContent.setExpiryDate(builder.expiryDate);
	}
	
	public static class Builder {
		private long msisdn;
		private Long gifterMsisdn;
		private Content content;
		private Bundle bundle;
		private Service service;
		private ContentService contentService;
		private Channel channel;
		private Date reminderDate;
		private Date expiryDate;
		
		public Builder(long msisdn, Content content) {
			this.msisdn = msisdn;
			this.content = content;
		}
		public Builder withGifterMsisdn(Long gifterMsisdn) {
			this.gifterMsisdn = gifterMsisdn;
			return this;
		}
		public Builder withBundle(Bundle bundle) {
			this.bundle = bundle;
			return this;
		}
		public Builder withService(Service service) {
			this.service = service;
			return this;
		}
		public Builder withContentService(ContentService contentService) {
			this.contentService = contentService;
			return this;
		}
		public Builder withChannel(Channel channel) {
			this.channel = channel;
			return this;
		}
		public Builder withReminderDate(Date reminderDate) {
			this.reminderDate = reminderDate;
			return this;
		}
		public Builder withExpiryDate(Date expiryDate) {
			this.expiryDate = expiryDate;
			return this;
		}
		public DownloadedContent build() {
			return new DownloadedContentBuilder(this).downloadedContent;
		}
	}

}
