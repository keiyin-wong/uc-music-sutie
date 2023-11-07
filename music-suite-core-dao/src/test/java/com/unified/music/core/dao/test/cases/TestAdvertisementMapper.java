package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.core.dao.mapper.AdvertisementMapper;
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
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestAdvertisementMapper implements TestMapper<Advertisement>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AdvertisementMapper advertisementMapper;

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
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Advertisement> advertisementList = advertisementMapper.getAll(null, null);

        advertisementList.stream().forEach((Advertisement a) -> {
            logger.info(a.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Advertisement dummy = this.prepareDummy();

        Advertisement selected = advertisementMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Advertisement dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.setFile("/sample/newfile.wav");
        dummy.setEnabled(false);
        dummy.setStartSchedule(new Date());
        dummy.setEndSchedule(new Date());

        int updated = advertisementMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Advertisement dummyUpdated = advertisementMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getFile().equals(dummyUpdated.getFile()));
        Assert.assertEquals(true, dummy.getApprovalStatus() == dummy.getApprovalStatus());
        Assert.assertEquals(true, dummy.isEnabled() == dummy.isEnabled());



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = albumMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = albumMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
