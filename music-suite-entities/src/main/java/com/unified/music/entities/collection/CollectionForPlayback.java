package com.unified.music.entities.collection;

import com.unified.music.entities.Identifiable;

import lombok.ToString;

@ToString
public class CollectionForPlayback  implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private int serviceId;
    private int servicePackageId;
    private boolean enabled = true;
    private boolean copyAllowed = true;
    
    private Long contentId;
    private String recordedFile;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public long getProfileMsisdn() {
		return profileMsisdn;
	}
	public void setProfileMsisdn(long profileMsisdn) {
		this.profileMsisdn = profileMsisdn;
	}
	public int getServiceId() {
		return serviceId;
	}
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	public int getServicePackageId() {
		return servicePackageId;
	}
	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public boolean isCopyAllowed() {
		return copyAllowed;
	}
	public void setCopyAllowed(boolean copyAllowed) {
		this.copyAllowed = copyAllowed;
	}
	public Long getContentId() {
		return contentId;
	}
	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}
	public String getRecordedFile() {
		return recordedFile;
	}
	public void setRecordedFile(String recordedFile) {
		this.recordedFile = recordedFile;
	}
    
    

}
