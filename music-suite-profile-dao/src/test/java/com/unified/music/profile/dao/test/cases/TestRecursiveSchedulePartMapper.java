package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import com.unified.music.entities.recursiveschedule.RecursiveSchedulePart;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestRecursiveSchedulePartMapper implements TestMapper<RecursiveSchedule>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    RecursiveScheduleMapper recursiveScheduleMapper;

    @Autowired
    RecursiveSchedulePartMapper recursiveSchedulePartMapper;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;

    @Autowired
    RecordedContentMapper recordedContentMapper;

    @Autowired
    CollectionMapper collectionMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public RecursiveSchedule prepareDummy() throws SQLException {

        RecursiveSchedule rs = new RecursiveSchedule();
        rs.setProfileMsisdn(111111);
        rs.setName("recursive schedule 1");
        rs.setEnabled(false);
        rs.setServiceId(1);
        rs.setStartSchedule(new Date());
        rs.setEndSchedule(new Date());
        rs.setGreetingEnabled(false);

        Profile profile = new Profile();
        profile.setMsisdn(1111111);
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
        downloadedContent.setDownloadPriceDescription("unit test price");;
        downloadedContent.getRenewalPrice().setId(1L);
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

        rs.setCollection(c);

        int id = recursiveScheduleMapper.insert(rs);

        Assert.assertEquals(true, (id > 0));

        return rs;

    }

    @Override
    public void cleanupDummy(RecursiveSchedule dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertRecursiveSchedulePart() throws Exception {

        RecursiveSchedule dummy = this.prepareDummy();

        List<RecursiveSchedulePart> recursiveSchedulePartList = new ArrayList<RecursiveSchedulePart>();

        RecursiveSchedulePart recursiveSchedulePart = new RecursiveSchedulePart();
        recursiveSchedulePart.setDayOfWeek(1);
        recursiveSchedulePart.setStartTime(new Time(8,0,0));
        recursiveSchedulePart.setEndTime(new Time(10,30,0));        

        recursiveSchedulePartList.add(recursiveSchedulePart);

        dummy.setRecursiveSchedulePartList(recursiveSchedulePartList);

        int rows = recursiveSchedulePartMapper.insertByRecursiveSchedule(dummy);

        Assert.assertEquals(true, (rows > 0));

        RecursiveSchedule updated = recursiveScheduleMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        logger.info(updated.toString());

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
