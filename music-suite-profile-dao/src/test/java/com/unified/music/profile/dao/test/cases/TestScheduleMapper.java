package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.schedule.Schedule;
import com.unified.music.profile.dao.mapper.*;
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
import java.sql.Time;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestScheduleMapper implements TestMapper<Schedule>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ScheduleMapper scheduleMapper;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    RecordedContentMapper recordedContentMapper;

    @Autowired
    CollectionMapper collectionMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Schedule prepareDummy() throws SQLException {

        Schedule s = new Schedule();
        s.setProfileMsisdn(333333);
        s.setName("schedule 3");
        s.setEnabled(false);
        s.setServiceId(1);
        s.setStartSchedule(new Date());
        s.setEndSchedule(new Date());
        s.setGreetingEnabled(false);

        Profile profile = new Profile();
        profile.setMsisdn(333333);
        profile.setPassword("1234");

        Assert.assertNotEquals(null, profileMapper);
        profileMapper.insert(profile);

        DownloadedContent downloadedContent = new DownloadedContent();
        downloadedContent.setProfileMsisdn(profile.getMsisdn());
        downloadedContent.setGifterMsisdn(1223333L);
        downloadedContent.getContent().setId(1L);
        downloadedContent.getBundle().setId(1L);
        downloadedContent.setServiceId(1);
        downloadedContent.setActivationStatus(DownloadedContent.ActivationStatus.INACTIVE);
        downloadedContent.setDownloadDate(new Date());
        downloadedContent.setDownloadChannel("CHANNEL1");
        downloadedContent.getDownloadPrice().setId(1L);
        downloadedContent.setDownloadPriceValue(111);
        downloadedContent.getRenewalPrice().setId(1L);
        downloadedContent.setDownloadPriceDescription("testing");
        downloadedContent.setDayLifecycle(11);
        downloadedContent.setExpiryDate(new Date());

        Assert.assertNotEquals(null, downloadedContentMapper);
        downloadedContentMapper.insert(downloadedContent);

        Collection c = new Collection();
        c.setEnabled(true);
        c.setProfileMsisdn(profile.getMsisdn());
        c.setDownloadedContent(downloadedContent);
        //c.setRecordedContent(recordedContent);
        c.setServiceId(downloadedContent.getServiceId());
        //c.setServiceId(recordedContent.getServiceId());

        Assert.assertNotEquals(null, collectionMapper);
        collectionMapper.insert(c);

        s.setCollection(c);

        int id = scheduleMapper.insert(s);

        Assert.assertEquals(true, (id > 0));

        return s;

    }

    @Override
    public void cleanupDummy(Schedule dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetByProfileMsisdn() throws Exception {

        Schedule dummy = this.prepareDummy();

        List<Schedule> selected = scheduleMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Schedule s) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), s.getProfileMsisdn());
            logger.info(s.toString());
        });

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetByProfileMsisdnAndServiceId() throws Exception {

        Schedule dummy = this.prepareDummy();

        List<Schedule> selected = scheduleMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Schedule s) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), s.getProfileMsisdn());
            Assert.assertEquals(dummy.getServiceId(), s.getServiceId());
            logger.info(s.toString());
        });

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        Schedule dummy = this.prepareDummy();

        Schedule selected = scheduleMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testInsert() throws Exception {
    	Schedule dummy =  this.prepareDummy();
    	dummy.setScheduleStartTime(Time.valueOf("22:33:59"));
    	int result = scheduleMapper.insert(dummy);
    	logger.info("inserted {}", result);
    }

    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        Schedule dummy = new Schedule();

        //Schedule selected = scheduleMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        dummy.setId((long)15);
        dummy.setName("haha name");
        dummy.setEnabled(false);
        dummy.setStartSchedule(new Date());
        dummy.setEndSchedule(new Date());
        dummy.setGreetingEnabled(true);
        dummy.setScheduleStartTime(Time.valueOf("22:45:00"));

        int updated = scheduleMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        //Schedule dummyUpdated = scheduleMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        //Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        //Assert.assertEquals(dummy.isEnabled(), dummyUpdated.isEnabled());
        //Assert.assertEquals(dummy.isGreetingEnabled(), dummyUpdated.isGreetingEnabled());

    }


    /*
    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Profile dummy = this.prepareDummy();

        Language language = new Language();
        language.setId(2);

        dummy.setLanguage(language);

        int updated = profileMapper.updateProfile(dummy);

        Assert.assertEquals(true, (updated > 0));

        Profile dummyUpdated = profileMapper.getProfileByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, dummy.getMsisdn() == dummyUpdated.getMsisdn());
        Assert.assertEquals(true, dummy.getPassword().equals(dummyUpdated.getPassword()));

        if(dummy.getLanguage() == null){
            Assert.assertEquals(true, dummy.getLanguage() == dummyUpdated.getLanguage());
        }
        else {
            Assert.assertEquals(true, dummy.getLanguage().getId() == dummyUpdated.getLanguage().getId());
        }



        logger.info(dummyUpdated.toString());

    }

    @Test
    //@Rollback(true)
    public void testDelete() throws Exception {

        Profile dummy = this.prepareDummy();

        int archived = profileMapper.archiveProfile(dummy);

        Assert.assertEquals(true, (archived == 1));

        int deleted = profileMapper.deleteProfile(dummy);

        Assert.assertEquals(true, (deleted == 1));

        Profile dummyDeleted = profileMapper.getProfileByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
