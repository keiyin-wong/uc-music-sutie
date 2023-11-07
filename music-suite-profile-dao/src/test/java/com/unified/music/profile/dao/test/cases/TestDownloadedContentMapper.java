package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.profile.dao.mapper.DownloadedContentMapper;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestDownloadedContentMapper implements TestMapper<DownloadedContent>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public DownloadedContent prepareDummy() throws SQLException{
        return this.prepareDummy(true, null);
    }

    public Profile prepareProfile() throws SQLException {

        Profile p = new Profile();
        p.setMsisdn(1111111);
        p.setPassword("1234");

        Assert.assertNotEquals(null, profileMapper);
        profileMapper.insert(p);

        return p;

    }

    public DownloadedContent prepareDummy(boolean insert, Profile profile) throws SQLException {

        if(profile == null){
            profile = this.prepareProfile();
        }

        DownloadedContent dc = new DownloadedContent();
        dc.setProfileMsisdn(profile.getMsisdn());
        dc.setGifterMsisdn(1223333L);
        dc.getContent().setId(1L);
        dc.getBundle().setId(1L);
        dc.setServiceId(1);
        dc.setActivationStatus(DownloadedContent.ActivationStatus.INACTIVE);
        dc.setDownloadDate(new Date());
        dc.setDownloadChannel("CHANNEL1");
        dc.getDownloadPrice().setId(1L);
        dc.setDownloadPriceValue(111);
        dc.getRenewalPrice().setId(1L);
        dc.setDayLifecycle(11);
        dc.setExpiryDate(new Date());

        if(insert){
            int id = downloadedContentMapper.insert(dc);
            Assert.assertEquals(true, (id > 0));
        }

        return dc;

    }

    @Override
    public void cleanupDummy(DownloadedContent dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdn() throws Exception {

        DownloadedContent dummy = this.prepareDummy();

        List<DownloadedContent> selected = downloadedContentMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((DownloadedContent dc) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), dc.getProfileMsisdn());
            logger.info(dc.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnContentIdServiceId() throws Exception {

        DownloadedContent dummy = this.prepareDummy();

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnContentIdServiceId(dummy.getProfileMsisdn(), dummy.getContent().getId(), dummy.getServiceId());

        Assert.assertEquals(dummy.getProfileMsisdn(), selected.getProfileMsisdn());
        Assert.assertEquals(dummy.getContent().getId(), selected.getContent().getId());
        Assert.assertEquals(dummy.getServiceId(), selected.getServiceId());
        logger.info(selected.toString());

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        DownloadedContent dummy = this.prepareDummy();

        DownloadedContent selected = downloadedContentMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testInsertBatch() throws Exception {

        Profile profile = this.prepareProfile();

        List<DownloadedContent> downloadedContentList = new ArrayList<>();

        downloadedContentList.add(this.prepareDummy(false, profile));
        downloadedContentList.add(this.prepareDummy(false, profile));

        downloadedContentList.get(0).setServiceId(1);
        downloadedContentList.get(1).setServiceId(2);

        int inserted = downloadedContentMapper.insertBatch(downloadedContentList);

        Assert.assertEquals(true, (inserted == downloadedContentList.size()));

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
