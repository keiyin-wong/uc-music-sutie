package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.recordedcontent.RecordedContent;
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
import java.util.Date;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestProfileExtensionMapper implements TestMapper<ProfileExtension>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ProfileExtensionMapper profileExtensionMapper;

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
    public ProfileExtension prepareDummy() throws SQLException {

        ProfileExtension pe = new ProfileExtension();
        pe.setProfileMsisdn(1111111);
        pe.setServiceId(1);
        pe.setEnabled(true);
        pe.setReverseEnabled(false);
        pe.setAdvertisementAllowed(true);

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

        pe.setDefaultCollection(c);
        pe.setDefaultKeymap(null);
        pe.setDefaultPlaylist(null);

        pe.setGlobalCurrentPosition(0);
        pe.setGlobalShuffle(true);
        pe.setNetworkDefaultEnabled(false);

        Assert.assertNotEquals(null, profileExtensionMapper);

        int id = profileExtensionMapper.insert(pe);

        Assert.assertEquals(true, (id > 0));

        return pe;

    }

    @Override
    public void cleanupDummy(ProfileExtension dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnAndServiceId() throws Exception {

        ProfileExtension dummy = this.prepareDummy();

        ProfileExtension selected = profileExtensionMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(dummy.getProfileMsisdn(), selected.getProfileMsisdn());
        Assert.assertEquals(dummy.getServiceId(), selected.getServiceId());

        logger.info(selected.toString());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        ProfileExtension dummy = this.prepareDummy();
        dummy.setEnabled(false);
        dummy.setReverseEnabled(true);
        dummy.setAdvertisementAllowed(false);
        dummy.setGlobalCurrentPosition(1);
        dummy.setGlobalShuffle(false);
        dummy.setNetworkDefaultEnabled(true);

        int updated = profileExtensionMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        ProfileExtension dummyUpdated = profileExtensionMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, dummy.isEnabled() == dummyUpdated.isEnabled());
        Assert.assertEquals(true, dummy.isReverseEnabled() == dummyUpdated.isReverseEnabled());
        Assert.assertEquals(true, dummy.isAdvertisementAllowed() == dummyUpdated.isAdvertisementAllowed());
        Assert.assertEquals(true, dummy.getGlobalCurrentPosition() == dummyUpdated.getGlobalCurrentPosition());
        Assert.assertEquals(true, dummy.isGlobalShuffle() == dummyUpdated.isGlobalShuffle());
        Assert.assertEquals(true, dummy.isNetworkDefaultEnabled() == dummyUpdated.isNetworkDefaultEnabled());

        logger.info(dummyUpdated.toString());

    }

    @Test
    //@Rollback(true)
    public void testDelete() throws Exception {

        ProfileExtension dummy = this.prepareDummy();

        int archived = profileExtensionMapper.archive(dummy);

        Assert.assertEquals(true, (archived == 1));

        int deleted = profileExtensionMapper.deleteByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, (deleted == 1));

        ProfileExtension dummyDeleted = profileExtensionMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, dummyDeleted == null);

    }


}
