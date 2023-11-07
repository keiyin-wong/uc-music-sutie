package com.unified.music.api.beanparam.bundle;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.FormParam;

@ToString
public class BundleBeanParam {

	@ApiParam(required = false)
    @FormParam("id")
    private Long id;
	
    @ApiParam(required = false)
    @FormParam("name")
    private String name;

    @ApiParam(required = false)
    @FormParam("description")
    private String description;

    @ApiParam(required = false)
    @FormParam("recommended")
    private Boolean recommended;

    @ApiParam(required = false)
    @FormParam("contentProviderId")
    private Long contentProviderId;

    @ApiParam(required = false, value = "format: yyyy-MM-dd")
    @FormParam("releaseDate")
    private String releaseDate;

    @ApiParam(required = false, value = "format: yyyy-MM-dd")
    @FormParam("deactivationDate")
    private String deactivationDate;

    @ApiParam(required = false, defaultValue = "true")
    @FormParam("giftAllowed")
    private Boolean giftAllowed;

    @ApiParam(required = false, defaultValue = "false")
    @FormParam("swapAllowed")
    private Boolean swapAllowed;

    @ApiParam(required = false, defaultValue = "true")
    @FormParam("charged")
    private Boolean charged;

    @ApiParam(required = false, defaultValue = "true")
    @FormParam("renewable")
    private Boolean renewable;

    @ApiParam(required = false)
    @FormParam("redemptionPoint")
    private Integer redemptionPoint;
    
//    @ApiParam(required = false)
//    @FormParam("serviceId")
//    private Integer serviceId;

    @ApiParam(required = false)
    @FormParam("downloadPriceId")
    private Long downloadPriceId;

    @ApiParam(required = false)
    @FormParam("renewalPriceId")
    private Long renewalPriceId;

    @ApiParam(required = false)
    @FormParam("dayLifecycle")
    private Integer dayLifecycle;
    
    @ApiParam(required = false)
    @FormParam("renewalDayLifecycle")
    private Integer renewalDayLifecycle;
    
    @ApiParam(required = false)
    @FormParam("dayLifecycleUnit")
    private String dayLifecycleUnit;
    
    @ApiParam(required = false)
    @FormParam("renewalDayLifecycleUnit")
    private String renewalDayLifecycleUnit;

    @ApiParam(required = false)
    @FormParam("translationNames")
    private String translationNames;

    @ApiParam(required = false)
    @FormParam("promptTempFileIds")
    private String promptTempFileIds;
    
    @ApiParam(required = false)
    @FormParam("approvedBy")
    private String approvedBy;
    
    @ApiParam(required = false)
    @FormParam("lastModifiedBy")
    private String lastModifiedBy;
    
    @ApiParam(required = false)
    @FormParam("createdBy")
    private String createdBy;
    
    
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getRecommended() {
        return recommended;
    }

    public void setRecommended(Boolean recommended) {
        this.recommended = recommended;
    }

    public Long getContentProviderId() {
        return contentProviderId;
    }

    public void setContentProviderId(Long contentProviderId) {
        this.contentProviderId = contentProviderId;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getDeactivationDate() {
        return deactivationDate;
    }

    public void setDeactivationDate(String deactivationDate) {
        this.deactivationDate = deactivationDate;
    }

    public Boolean getGiftAllowed() {
        return giftAllowed;
    }

    public void setGiftAllowed(Boolean giftAllowed) {
        this.giftAllowed = giftAllowed;
    }

    public Boolean getSwapAllowed() {
        return swapAllowed;
    }

    public void setSwapAllowed(Boolean swapAllowed) {
        this.swapAllowed = swapAllowed;
    }

    public Boolean getCharged() {
        return charged;
    }

    public void setCharged(Boolean charged) {
        this.charged = charged;
    }

    public Boolean getRenewable() {
        return renewable;
    }

    public void setRenewable(Boolean renewable) {
        this.renewable = renewable;
    }

    public Integer getRedemptionPoint() {
        return redemptionPoint;
    }

    public void setRedemptionPoint(Integer redemptionPoint) {
        this.redemptionPoint = redemptionPoint;
    }    

//    public Integer getServiceId() {
//		return serviceId;
//	}
//
//	public void setServiceId(Integer serviceId) {
//		this.serviceId = serviceId;
//	}

	public Long getDownloadPriceId() {
        return downloadPriceId;
    }

    public void setDownloadPriceId(Long downloadPriceId) {
        this.downloadPriceId = downloadPriceId;
    }

    public Long getRenewalPriceId() {
        return renewalPriceId;
    }

    public void setRenewalPriceId(Long renewalPriceId) {
        this.renewalPriceId = renewalPriceId;
    }

    public Integer getDayLifecycle() {
        return dayLifecycle;
    }

    public void setDayLifecycle(Integer dayLifecycle) {
        this.dayLifecycle = dayLifecycle;
    }

    public String getTranslationNames() {
        return translationNames;
    }

    public void setTranslationNames(String translationNames) {
        this.translationNames = translationNames;
    }

    public String getPromptTempFileIds() {
        return promptTempFileIds;
    }

    public void setPromptTempFileIds(String promptTempFileIds) {
        this.promptTempFileIds = promptTempFileIds;
    }

	public Integer getRenewalDayLifecycle() {
		return renewalDayLifecycle;
	}

	public void setRenewalDayLifecycle(Integer renewalDayLifecycle) {
		this.renewalDayLifecycle = renewalDayLifecycle;
	}

	public String getDayLifecycleUnit() {
		return dayLifecycleUnit;
	}

	public void setDayLifecycleUnit(String dayLifecycleUnit) {
		this.dayLifecycleUnit = dayLifecycleUnit;
	}

	public String getRenewalDayLifecycleUnit() {
		return renewalDayLifecycleUnit;
	}

	public void setRenewalDayLifecycleUnit(String renewalDayLifecycleUnit) {
		this.renewalDayLifecycleUnit = renewalDayLifecycleUnit;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getLastModifiedBy() {
		return lastModifiedBy;
	}

	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
}
