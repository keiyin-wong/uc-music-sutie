package com.unified.music.api.beanparam.contentprovider;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import javax.ws.rs.FormParam;

@ToString
public class ContentProviderAdditionalIdRangeBeanParam {

    @ApiParam(required = false)
    @FormParam("name")
    private String name;
    
    @ApiParam(required = false)
    @FormParam("cpCode")
    private String cpCode;
    
    @ApiParam(required = false)
    @FormParam("isTrustedCp")
    private Integer isTrustedCp;
    
    @ApiParam(required = false, value="primary ID min")
    @FormParam("contentIdMin")
    private Long contentIdMin;
    
    @ApiParam(required = false, value="primary ID max")
    @FormParam("contentIdMax")
    private Long contentIdMax;
    
    @ApiParam(required = false, value="Additional ID range. Format: min-max and each range separated by comma (i.e. 101-200,201-300)")
	@FormParam("rangeList")
	private String rangeList;

    @ApiParam(required = false)
    @FormParam("translationNames")
    private String translationNames;

    @ApiParam(required = false)
    @FormParam("promptTempFileIds")
    private String promptTempFileIds;
    
    @ApiParam(required = false)
    @FormParam("emailGroupList")
    private String emailGroup;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpCode() {
		return cpCode;
	}

	public void setCpCode(String cpCode) {
		this.cpCode = cpCode;
	}

	public Integer getIsTrustedCp() {
		return isTrustedCp;
	}

	public void setIsTrustedCp(Integer isTrustedCp) {
		this.isTrustedCp = isTrustedCp;
	}
	
	public Long getContentIdMin() {
		return contentIdMin;
	}

	public void setContentIdMin(Long contentIdMin) {
		this.contentIdMin = contentIdMin;
	}

	public Long getContentIdMax() {
		return contentIdMax;
	}

	public void setContentIdMax(Long contentIdMax) {
		this.contentIdMax = contentIdMax;
	}

	public String getRangeList() {
		return rangeList;
	}

	public void setRangeList(String rangeList) {
		this.rangeList = rangeList;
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
 
    public String getEmailGroup() {
		return emailGroup;
	}

	public void setEmailGroup(String emailGroup) {
		this.emailGroup = emailGroup;
	}

	@Override
	public String toString() {
		return "ContentProviderAdditionalIdRangeBeanParam [name=" + name + ", cpCode=" + cpCode + ", isTrustedCp="
				+ isTrustedCp + ", rangeList=" + rangeList + ", translationNames=" + translationNames
				+ ", promptTempFileIds=" + promptTempFileIds + ", emailGroup=" + emailGroup + "]";
	}
	
	
}
