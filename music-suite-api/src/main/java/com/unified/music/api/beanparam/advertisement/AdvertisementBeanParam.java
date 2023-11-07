package com.unified.music.api.beanparam.advertisement;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataParam;

@ToString
public class AdvertisementBeanParam {

    @ApiParam(required = false)
    @FormDataParam("name")
    private String name;

    @ApiParam(required = false)
    @FormDataParam("contentProviderId")
    private Long contentProviderId;

    @ApiParam(required = false)
    @FormDataParam("linkedBundleId")
    private Long linkedBundleId;

    @ApiParam(required = false)
    @FormDataParam("linkedContentId")
    private Long linkedContentId;

    @ApiParam(required = false)
    @FormDataParam("targetLanguageId")
    private Long targetLanguageId;

    @ApiParam(required = false)
    @FormDataParam("serviceCodes")
    private String serviceCodes;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getContentProviderId() {
        return contentProviderId;
    }

    public void setContentProviderId(Long contentProviderId) {
        this.contentProviderId = contentProviderId;
    }

    public Long getLinkedBundleId() {
        return linkedBundleId;
    }

    public void setLinkedBundleId(Long linkedBundleId) {
        this.linkedBundleId = linkedBundleId;
    }

    public Long getLinkedContentId() {
        return linkedContentId;
    }

    public void setLinkedContentId(Long linkedContentId) {
        this.linkedContentId = linkedContentId;
    }

    public Long getTargetLanguageId() {
        return targetLanguageId;
    }

    public void setTargetLanguageId(Long targetLanguageId) {
        this.targetLanguageId = targetLanguageId;
    }

    public String getServiceCodes() {
        return serviceCodes;
    }

    public void setServiceCodes(String serviceCodes) {
        this.serviceCodes = serviceCodes;
    }
}
