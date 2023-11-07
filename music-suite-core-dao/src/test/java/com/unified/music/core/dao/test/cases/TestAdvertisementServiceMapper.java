package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.advertisement.AdvertisementService;
import com.unified.music.entities.service.Service;
import com.unified.music.core.dao.mapper.AdvertisementMapper;
import com.unified.music.core.dao.mapper.AdvertisementServiceMapper;
import com.unified.music.core.dao.mapper.ServiceMapper;
import com.unified.music.core.dao.test.rules.LogTestRule;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestAdvertisementServiceMapper implements TestMapper<Advertisement>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AdvertisementMapper advertisementMapper;

    @Autowired
    ServiceMapper serviceMapper;

    @Autowired
    AdvertisementServiceMapper advertisementServiceMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Advertisement prepareDummy() throws SQLException {

        Advertisement a = new Advertisement();
        a.setId(advertisementMapper.getNextId());
        a.setName("advertisement 1");
        a.setFile("/sample/path/advertisement1");

        a.setEnabled(false);
        a.setLinkedBundle(null);
        a.setLinkedContent(null);
        a.setTargetLanguage(null);
        a.setStartSchedule(new Date());
        a.setEndSchedule(new Date());

        Assert.assertNotEquals(null, advertisementMapper);

        int id = advertisementMapper.insert(a);

        Assert.assertEquals(true, (id > 0));

        return a;

    }

    @Override
    public void cleanupDummy(Advertisement dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertAdvertisementService() throws Exception {

        Advertisement a = this.prepareDummy();

        List<AdvertisementService> advertisementServiceList = new ArrayList<AdvertisementService>();

        AdvertisementService advertisementService = new AdvertisementService();

        Service s = new Service();
        s.setName("channel 1");
        s.setCode("CHANNEL1");
        s.setDescription("this is a description");
        s.setParentService(null);
        s.setEnabled(true);
        s.setShow(true);
        serviceMapper.insert(s);

        advertisementService.setService(s);

        advertisementServiceList.add(advertisementService);

        a.setAdvertisementServiceList(advertisementServiceList);

        int rows = advertisementServiceMapper.insertByAdvertisement(a);

        Assert.assertEquals(true, (rows > 0));

        Advertisement updated = advertisementMapper.getById(a.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteAdvertisementService() throws Exception {

        Advertisement a = this.prepareDummy();

        List<AdvertisementService> advertisementServiceList = new ArrayList<AdvertisementService>();

        AdvertisementService advertisementService = new AdvertisementService();

        Service s = new Service();
        s.setName("channel 1");
        s.setCode("CHANNEL1");
        s.setDescription("this is a description");
        s.setParentService(null);
        s.setEnabled(true);
        s.setShow(true);
        serviceMapper.insert(s);

        advertisementService.setService(s);

        advertisementServiceList.add(advertisementService);

        a.setAdvertisementServiceList(advertisementServiceList);

        advertisementServiceMapper.insertByAdvertisement(a);

        logger.info(a.toString());

        int rows = advertisementServiceMapper.deleteByAdvertisementId(a.getId());

        Assert.assertEquals(true, (rows > 0));

        Advertisement updated = advertisementMapper.getById(a.getId());

        logger.info(updated.toString());

    }


}
