package com.unified.music.entities.profile;

import java.util.Date;

import com.unified.music.entities.language.Language;

import io.swagger.annotations.ApiModel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ApiModel
@ToString
@Getter
@Setter
public class ProfilePasswordHistory {

	private long id;
    private long msisdn;
    @ToString.Exclude String password;
    private Date recordCreateDate;
    private Date recordLastUpdate;
}
