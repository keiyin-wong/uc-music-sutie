package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.profile.dao.mapper.ProfileMapper;
import com.unified.music.profile.dao.mapper.RecordedContentMapper;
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
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestRecordedContentMapper implements TestMapper<RecordedContent>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    RecordedContentMapper recordedContentMapper;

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
    public void testGetByProfileMsisdn() throws Exception {

        RecordedContent dummy = this.prepareDummy();

        List<RecordedContent> selected = recordedContentMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((RecordedContent rc) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), rc.getProfileMsisdn());
            logger.info(rc.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        RecordedContent dummy = this.prepareDummy();

        RecordedContent selected = recordedContentMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        RecordedContent dummy = this.prepareDummy();

        RecordedContent selected = recordedContentMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        dummy.setName("NEWNAME");

        int updated = recordedContentMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        RecordedContent dummyUpdated = recordedContentMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));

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
