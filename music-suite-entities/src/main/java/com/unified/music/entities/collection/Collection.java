package com.unified.music.entities.collection;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.Identifiable;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.recordedcontent.RecordedContent;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class Collection implements Identifiable {

    private Long id;
    private long profileMsisdn;
    private DownloadedContent downloadedContent;
    private RecordedContent recordedContent;
    private int serviceId;
    private int servicePackageId;
    private boolean enabled = true;
    private boolean copyAllowed = true;
    private String servicePackageName;
    private short activationStatus;
    private long downloadPriceValue;
    private long renewalPriceValue;
    private String downloadChannel;
    private CollectionDefault collectionDefault;
    private CollectionEnableDisable collectionEnableDisable;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setProfileMsisdn(long profileMsisdn) {
        this.profileMsisdn = profileMsisdn;
    }

    public void setDownloadedContent(DownloadedContent downloadedContent) {
        this.downloadedContent = downloadedContent;
    }

    public void setRecordedContent(RecordedContent recordedContent) {
        this.recordedContent = recordedContent;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setCopyAllowed(boolean copyAllowed) {
        this.copyAllowed = copyAllowed;
    }

    public short getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(short activationStatus) {
		this.activationStatus = activationStatus;
	}
	
	@ApiModelProperty(required = false)
	public long getDownloadPriceValue() {
		return downloadPriceValue;
	}
	
	@ApiModelProperty(required = false)
	public long getRenewalPriceValue() {
		return renewalPriceValue;
	}
	
	public void setDownloadPriceValue(long downloadPriceValue) {
		this.downloadPriceValue = downloadPriceValue;
	}

	public void setRenewalPriceValue(long renewalPriceValue) {
		this.renewalPriceValue = renewalPriceValue;
	}

	@Override
    public Long getId() {
        return id;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public long getProfileMsisdn() {
        return profileMsisdn;
    }

    @ApiModelProperty(required = false)
    public DownloadedContent getDownloadedContent() {
        return downloadedContent;
    }

    @ApiModelProperty(required = false)
    public RecordedContent getRecordedContent() {
        return recordedContent;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public int getServiceId() {
        return serviceId;
    }
        
    @ApiModelProperty(required = false, value="If not available, it means this content was not linked to any subscription profile (i.e. ala-carte download")
    public int getServicePackageId() {
		return servicePackageId;
	}

	public void setServicePackageId(int servicePackageId) {
		this.servicePackageId = servicePackageId;
	}

	@ApiModelProperty(required = true)
    public boolean isEnabled() {
        return enabled;
    }

    @ApiModelProperty(required = true)
    public boolean isCopyAllowed() {
        return copyAllowed;
    }

    @ApiModelProperty(required = true)
	public String getServicePackageName() {
		return servicePackageName;
	}

	public void setServicePackageName(String servicePackageName) {
		this.servicePackageName = servicePackageName;
	}

	public String getDownloadChannel() {
		return downloadChannel;
	}

	public void setDownloadChannel(String downloadChannel) {
		this.downloadChannel = downloadChannel;
	}

	public CollectionDefault getCollectionDefault() {
		return collectionDefault;
	}

	public void setCollectionDefault(CollectionDefault collectionDefault) {
		this.collectionDefault = collectionDefault;
	}

	public CollectionEnableDisable getCollectionEnableDisable() {
		return collectionEnableDisable;
	}

	public void setCollectionEnableDisable(CollectionEnableDisable collectionEnableDisable) {
		this.collectionEnableDisable = collectionEnableDisable;
	}
}
