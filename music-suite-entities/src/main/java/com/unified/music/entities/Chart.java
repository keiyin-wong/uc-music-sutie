package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;

@ApiModel
@ToString
public class Chart<T> implements Promptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Translation> translationList;
    private List<ChartItem<T>> chartItemList;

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

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setTranslationList(List<Translation> translationList) {
        this.translationList = translationList;
    }

    public void setChartItemList(List<ChartItem<T>> chartItemList) {
        this.chartItemList = chartItemList;
    }


    @ApiModelProperty(required = true)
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

    @ApiModelProperty(required = true)
    public List<Translation> getTranslationList() {
        return translationList;
    }

    @ApiModelProperty(required = true)
    public List<ChartItem<T>> getChartItemList() {
        return chartItemList;
    }

}
