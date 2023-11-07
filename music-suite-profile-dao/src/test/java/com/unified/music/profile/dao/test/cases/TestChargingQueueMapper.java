package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.chargingqueue.ChargingQueue;
import com.unified.music.profile.dao.mapper.ChargingQueueMapper;
import com.unified.music.profile.dao.test.rules.LogTestRule;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestChargingQueueMapper implements TestMapper<ChargingQueue>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ChargingQueueMapper chargingQueueMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public ChargingQueue prepareDummy() throws SQLException {

        ChargingQueue cq = new ChargingQueue();
        cq.setProfileMsisdn(111111);
        cq.setTransactionId("12345");
        cq.setExternalBillId("23456");
        cq.setDownloadedBundleId(1L);
        cq.setDownloadedContentId(null);
        cq.setRenewalId(null);
        cq.setPriceId(1L);
        cq.setPriceDescription("AAA");
        cq.setPriceValue(111);

        Assert.assertNotEquals(null, chargingQueueMapper);

        int id = chargingQueueMapper.insert(cq);

        Assert.assertEquals(true, (id > 0));

        return cq;

    }

    @Override
    public void cleanupDummy(ChargingQueue dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnAndTransactionId() throws Exception {

        ChargingQueue dummy = this.prepareDummy();

        ChargingQueue selected = chargingQueueMapper.getByProfileMsisdnAndTransactionId(dummy.getProfileMsisdn(), dummy.getTransactionId());

        Assert.assertEquals(dummy.getProfileMsisdn(), selected.getProfileMsisdn());
        Assert.assertEquals(true, dummy.getTransactionId().equals(selected.getTransactionId()));

        logger.info(selected.toString());

    }


}
