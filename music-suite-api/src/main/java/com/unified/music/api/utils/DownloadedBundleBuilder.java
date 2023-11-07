package com.unified.music.api.utils;

import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;

import java.util.Date;

public class DownloadedBundleBuilder {
	
	private final DownloadedBundle downloadedBundle;
	
	private DownloadedBundleBuilder(Builder builder) {

		this.downloadedBundle = new DownloadedBundle();
        downloadedBundle.setProfileMsisdn(builder.msisdn);
        downloadedBundle.setGifterMsisdn(builder.gifterMsisdn);
        downloadedBundle.getBundle().setId(builder.bundle.getId());
        downloadedBundle.setActivationStatus(DownloadedBundle.ActivationStatus.ACTIVE);
        downloadedBundle.setDownloadDate(new Date());
        downloadedBundle.setDownloadChannel(builder.channel.getCode());
        downloadedBundle.getDownloadPrice().setId(builder.bundle.getDownloadPrice().getId());
        downloadedBundle.setDownloadPriceDescription(builder.bundle.getDownloadPrice().getDescription());

        if(builder.bundle.isCharged()){
            downloadedBundle.setDownloadPriceValue(builder.bundle.getDownloadPrice().getValue());
        }
        else {
            downloadedBundle.setDownloadPriceValue(0);
        }

        downloadedBundle.setDayLifecycle(builder.bundle.getRenewalDayLifecycle());
        downloadedBundle.setRenewable(builder.bundle.isRenewable());
        downloadedBundle.getRenewalPrice().setId(builder.bundle.getRenewalPrice().getId());
    	downloadedBundle.setReminderDate(builder.reminderDate);	
        downloadedBundle.setExpiryDate(builder.expiryDate);
	}

	public static class Builder {
		private long msisdn;
		private Long gifterMsisdn;
		private Bundle bundle;
		private Channel channel;
		private Date reminderDate;
		private Date expiryDate;
		
		public Builder(long msisdn, Bundle bundle) {
			this.msisdn = msisdn;
			this.bundle = bundle;
		}
		
		public Builder withGifterMsisdn(Long gifterMsisdn) {
			this.gifterMsisdn = gifterMsisdn;
			return this;
		}
		public Builder withBundle(Bundle bundle) {
			this.bundle = bundle;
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
		public DownloadedBundle build() {
			return new DownloadedBundleBuilder(this).downloadedBundle;
		}
	}
}
