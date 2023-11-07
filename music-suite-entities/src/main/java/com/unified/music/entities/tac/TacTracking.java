package com.unified.music.entities.tac;

import lombok.ToString;

import java.util.Date;

@ToString
public class TacTracking {


//    CREATE TABLE `tac_tracking` (
//        `id` bigint(11) NOT NULL AUTO_INCREMENT,
//        `msisdn` bigint(20) NOT NULL,
//        `action_code` int(5) NOT NULL,
//        `tac` varchar(50) NOT NULL,
//        `record_create_date` datetime DEFAULT current_timestamp(),
//        `record_last_update` datetime DEFAULT current_timestamp() ON UPDATE current_timestamp(),
//        PRIMARY KEY (`id`)
//        UNIQUE KEY `idx_msisdn_action_code` (`msisdn`,`action_code`)
//    ) ENGINE=InnoDB DEFAULT CHARSET=latin1

    private Long id;
    private Long msisdn;
    private Integer actionCode;
    private String tac;
    private Date recordCreateDate;
    private Date recordLastUpdate;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(Long msisdn) {
        this.msisdn = msisdn;
    }

    public Integer getActionCode() {
        return actionCode;
    }

    public void setActionCode(Integer actionCode) {
        this.actionCode = actionCode;
    }

    public String getTac() {
        return tac;
    }

    public void setTac(String tac) {
        this.tac = tac;
    }

    public Date getRecordCreateDate() {
        return recordCreateDate;
    }

    public void setRecordCreateDate(Date recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public Date getRecordLastUpdate() {
        return recordLastUpdate;
    }

    public void setRecordLastUpdate(Date recordLastUpdate) {
        this.recordLastUpdate = recordLastUpdate;
    }
}
