package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.tac.TacTracking;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TacTrackingMapper {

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

    /**
     * insert on duplicate update
     * @param msisdn
     * @param actionCode
     * @param tac
     * @return number of row persisted
     */
    public int persistTacTracking(
            @Param("msisdn") Long msisdn,
            @Param("actionCode") Integer actionCode,
            @Param("tac") String tac);

    public TacTracking getTacTrackingByMsisdnAndActionCode(
    		@Param("msisdn") Long msisdn,
    		@Param("actionCode") Integer actionCode);

}
