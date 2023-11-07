package com.unified.music.api.beanparam.profile;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

@ToString
public class ProfilePasswordParam {

    @ApiParam(required = true)
    private String originalPassword;

    @ApiParam(required = true)
    private String newPassword;

    public String getOriginalPassword() {
        return originalPassword;
    }

    public void setOriginalPassword(String originalPassword) {
        this.originalPassword = originalPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
