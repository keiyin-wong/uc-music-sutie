package com.unified.music.entities.genre;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

@ApiModel
@ToString
public class Genre implements MultiplePromptable {

    private Long id;
    private String name;
    private Prompt prompt = new Prompt();
    private Integer displayPosition;
    private boolean show = true;
    private Long parentGenreId;
    private String parentGenreName;
    private Date recordCreateDate;
    private Date recordLastUpdate;
    private List<Genre> childGenreList;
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

    public void setParentGenreId(Long parentGenreId) {
        this.parentGenreId = parentGenreId;
    }

    public void setParentId(Long parentGenreId){
        this.setParentGenreId(parentGenreId);
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }

    public void setChildGenreList(List<Genre> childGenreList) {
        this.childGenreList = childGenreList;
    }

    public void setChildren(List<Genre> childGenreList){
        this.setChildGenreList(childGenreList);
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
    
    
    public void setPromptFile(String promptFile) {
        prompt.setPromptFile(promptFile);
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

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Long getParentGenreId() {
        return parentGenreId;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public Long getParentId() {
        return this.getParentGenreId();
    }

    @ApiModelProperty(required = true)
    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    @ApiModelProperty(required = true)
    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    @ApiModelProperty(hidden = true) @JsonIgnore
    public List<Genre> getChildGenreList() {
        return childGenreList;
    }

    @ApiModelProperty(required = true)
    public List<Genre> getChildren() {
        return this.getChildGenreList();
    }

    @Override
    public List<Translation> getTranslationList() {
        return translationList;
    }

    public String getParentGenreName() {
		return parentGenreName;
	}

	public void setParentGenreName(String parentGenreName) {
		this.parentGenreName = parentGenreName;
	}

	public Stream<Genre> flatten(){

        if(this.childGenreList != null){
            return Stream.concat(Stream.of(this), this.childGenreList.stream().filter(i -> i != null).map(i -> {

                i.setParentId(this.getId());
                return i;

            }).flatMap(Genre::flatten));
        }
        else {
            return Stream.of(this);
        }



    }

}
