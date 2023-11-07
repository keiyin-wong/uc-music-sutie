package com.unified.music.entities.collection;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class FlatCollection {

//	SELECT 
//		c.profile_msisdn AS profileMsisdn,
//		c.id AS collectionId,
//		c.downloaded_content_id AS downloadedContentId, 
//		db.id AS downloadedBundleId,
//		c.service_package_id AS servicePackageId,
//		dc.content_id AS contentId,
//		db.bundle_id AS bundleId,
//		IF(db.activation_status IS NOT NULL, db.activation_status, dc.activation_status) AS `status`,
//		IF(db.download_price_id IS NOT NULL, db.download_price_id, dc.download_price_id) AS downloadPriceId 
//	FROM `collection` c 
//	LEFT JOIN `downloaded_content` dc ON (c.downloaded_content_id = dc.id AND dc.profile_msisdn = c.profile_msisdn) 
//	LEFT JOIN `downloaded_bundle` db ON (db.bundle_id = dc.bundle_id AND db.profile_msisdn = dc.profile_msisdn)
	
	private long collectionId;
	private long downloadedContentId;
	private long downloadedBundleId = -1;	
	private int servicePackageId;
	private long contentId;
	private long bundleId = -1;	
	private int status;
	private int downloadPriceId;
	public long getCollectionId() {
		return collectionId;
	}
	public void setCollectionId(long collectionId) {
		this.collectionId = collectionId;
	}
	public long getDownloadedContentId() {
		return downloadedContentId;
	}
	public void setDownloadedContentId(long downloadedContentId) {
		this.downloadedContentId = downloadedContentId;
	}
	public long getDownloadedBundleId() {
		return downloadedBundleId;
	}
	public void setDownloadedBundleId(long downloadedBundleId) {
		this.downloadedBundleId = downloadedBundleId;
	}
	public int getServicePackageId() {
		return servicePackageId;
	}
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	public long getContentId() {
		return contentId;
	}
	public void setContentId(long contentId) {
		this.contentId = contentId;
	}
	public long getBundleId() {
		return bundleId;
	}
	public void setBundleId(long bundleId) {
		this.bundleId = bundleId;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public int getDownloadPriceId() {
		return downloadPriceId;
	}
	public void setDownloadPriceId(int downloadPriceId) {
		this.downloadPriceId = downloadPriceId;
	}	
}
