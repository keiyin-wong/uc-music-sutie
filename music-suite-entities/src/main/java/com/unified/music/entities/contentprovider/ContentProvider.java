package com.unified.music.entities.contentprovider;

import com.unified.music.entities.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;
import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class ContentProvider implements MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private String cpCode;
    private Integer isTrustedCp;
    private Long contentIdMin; 
    private Long contentIdMax;
    private Integer isRangeIdAvailable;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Translation> translationList;
    private String emailGroup;
    private List<String> emailGroupList;
    private List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList;

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setPrompt(Prompt prompt) {
        this.prompt = prompt;
    }
    
    public void setPromptFile(String promptFile) {
        this.prompt.setPromptFile(promptFile);
    }
    
    public void setPromptUrl(String promptUrl) {
        this.prompt.setPromptUrl(promptUrl);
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
	
	public Integer getIsRangeIdAvailable() {
		return isRangeIdAvailable;
	}

	public void setIsRangeIdAvailable(Integer isRangeIdAvailable) {
		this.isRangeIdAvailable = isRangeIdAvailable;
	}

	public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    @Override
    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }


    @Override
    public Long getId() {
        return id;
    }

	@ApiModelProperty(required = true)
    public String getName() {
        return name;
    }

    @Override
    public Prompt getPrompt() {
        return prompt;
    }

    @Override
    public String getPromptFile() {
        return prompt.getPromptFile();
    }

    @Override
    public String getPromptUrl() {
        return prompt.getPromptUrl();
    }
    
    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @Override
    public List<Translation> getTranslationList() {
        return translationList;
    }

	public String getEmailGroup() {
		return emailGroup;
	}

	public void setEmailGroup(String emailGroup) {
		this.emailGroup = emailGroup;
	}

	public List<String> getEmailGroupList() {
		return emailGroupList;
	}

	public void setEmailGroupList(List<String> emailGroupList) {
		this.emailGroupList = emailGroupList;
	}

	public List<ContentProviderAdditionalIdRange> getContentProviderAdditionalIdRangeList() {
		return contentProviderAdditionalIdRangeList;
	}

	public void setContentProviderAdditionalIdRangeList(List<ContentProviderAdditionalIdRange> contentProviderAdditionalIdRangeList) {
		this.contentProviderAdditionalIdRangeList = contentProviderAdditionalIdRangeList;
	}
	
}
