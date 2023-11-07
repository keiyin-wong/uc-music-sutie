package com.unified.music.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.service.Service;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;

@ApiModel
@ToString
public class ChartItem<T> {

    private long id;
    private T chartItem;
    private int rankNumber;
    private Date relatedDate;
    private Integer relatedTotal;
    private Date recordCreateDate;
    private Date recordLastUpdate;

    public void setId(long id) {
        this.id = id;
    }

    public void setChartItem(T chartItem) {
        this.chartItem = chartItem;
    }

    public void setRankNumber(int rankNumber) {
        this.rankNumber = rankNumber;
    }

    public void setRelatedDate(Date relatedDate) {
        this.relatedDate = relatedDate;
    }

    public void setRelatedTotal(Integer relatedTotal) {
        this.relatedTotal = relatedTotal;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }


    @ApiModelProperty(required = true)
    public long getId() {
        return id;
    }

    @ApiModelProperty(required = true)
    public T getChartItem() {
        return chartItem;
    }

    @ApiModelProperty(required = true)
    public int getRankNumber() {
        return rankNumber;
    }

    @ApiModelProperty(required = true)
    public Date getRelatedDate() {
        return relatedDate;
    }

    @ApiModelProperty(required = true)
    public Integer getRelatedTotal() {
        return relatedTotal;
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

}
