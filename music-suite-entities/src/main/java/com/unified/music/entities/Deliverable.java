package com.unified.music.entities;

import lombok.ToString;

public interface Deliverable {

    public enum DeliveryStatus {

        PENDING(0),
        DELIVERY_SUCCESS(1),
        DELIVERY_FAILED(2);

        private int value;

        DeliveryStatus(int value){
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    public void setDeliveryStatus(DeliveryStatus deliveryStatus);

    public DeliveryStatus getDeliveryStatus();

}
