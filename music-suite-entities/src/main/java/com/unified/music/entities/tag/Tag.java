package com.unified.music.entities.tag;

import com.unified.music.entities.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class Tag implements MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private Integer displayPosition;
    private boolean show = true;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Translation> translationList;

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

    public void setDisplayPosition(Integer displayPosition) {
        this.displayPosition = displayPosition;
    }

    public void setShow(boolean show) {
        this.show = show;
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

    @ApiModelProperty(required = false)
    public Integer getDisplayPosition() {
        return displayPosition;
    }

    @ApiModelProperty(required = true)
    public boolean isShow() {
        return show;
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

}
