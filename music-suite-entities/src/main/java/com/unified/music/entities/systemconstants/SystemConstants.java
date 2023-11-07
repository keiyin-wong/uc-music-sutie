package com.unified.music.entities.systemconstants;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel
@Data
public class SystemConstants {

	private int id;
	private String constantName;
	private String constantKey;
	private String constantValue;
	private String constantDisplay;
	private String owner;
	private boolean enabled;
	@ApiModelProperty(hidden = true) @JsonIgnore private Date recordCreateDate;
	@ApiModelProperty(hidden = true) @JsonIgnore private Date recordLastUpdate;
}
