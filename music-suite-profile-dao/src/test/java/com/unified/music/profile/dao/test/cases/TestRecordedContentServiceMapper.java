package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.entities.recordedcontent.RecordedContentService;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestRecordedContentServiceMapper implements TestMapper<RecordedContent>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    RecordedContentMapper recordedContentMapper;

    @Autowired
    RecordedContentServiceMapper recordedContentServiceMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public RecordedContent prepareDummy() throws SQLException {

        Profile p = new Profile();
        p.setMsisdn(1111111);
        p.setPassword("1234");

        Assert.assertNotEquals(null, profileMapper);
        profileMapper.insert(p);

        RecordedContent rc = new RecordedContent();
        rc.setProfileMsisdn(p.getMsisdn());

        rc.setName("recorded content 1");
        rc.setFile("/sample/path/recordedContent1.wav");
        rc.setApprovalStatus(RecordedContent.ApprovalStatus.PENDING);

        int id = recordedContentMapper.insert(rc);

        Assert.assertEquals(true, (id > 0));

        return rc;

    }

    @Override
    public void cleanupDummy(RecordedContent dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertRecordedContentService() throws Exception {

        RecordedContent dummy = this.prepareDummy();

        List<RecordedContentService> recordedContentServiceList = new ArrayList<RecordedContentService>();

        RecordedContentService recordedContentService = new RecordedContentService();
        recordedContentService.setServiceId(1);

        recordedContentServiceList.add(recordedContentService);

        dummy.setRecordedContentServiceList(recordedContentServiceList);

        int rows = recordedContentServiceMapper.insertByRecordedContent(dummy);

        Assert.assertEquals(true, (rows > 0));

        RecordedContent updated = recordedContentMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        logger.info(updated.toString());

    }


    @Test
    @Rollback(true)
    public void testDeleteRecordedContentService() throws Exception {

        RecordedContent dummy = this.prepareDummy();

        List<RecordedContentService> recordedContentServiceList = new ArrayList<RecordedContentService>();

        RecordedContentService recordedContentService = new RecordedContentService();
        recordedContentService.setServiceId(1);

        recordedContentServiceList.add(recordedContentService);

        dummy.setRecordedContentServiceList(recordedContentServiceList);

        recordedContentServiceMapper.insertByRecordedContent(dummy);

        logger.info(dummy.toString());

        int rows = recordedContentServiceMapper.deleteByRecordedContentId(dummy.getId());

        Assert.assertEquals(true, (rows > 0));

        RecordedContent updated = recordedContentMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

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
