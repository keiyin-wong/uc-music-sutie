package com.unified.music.entities;

import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface Activatable {

    public enum ActivationStatus {

        INACTIVE(0),
        ACTIVE(1),
        SUSPENDED(2);

        private int value;

        ActivationStatus(int value){
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    public void setActivationStatus(ActivationStatus activationStatus);

    @ApiModelProperty(required = true)
    public ActivationStatus getActivationStatus();

}
