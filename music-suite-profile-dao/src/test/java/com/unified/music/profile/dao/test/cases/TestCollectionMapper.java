package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.recordedcontent.RecordedContent;
import com.unified.music.profile.dao.mapper.CollectionMapper;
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
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestCollectionMapper implements TestMapper<Collection>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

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
    public Collection prepareDummy() throws SQLException {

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

        /*
        RecordedContent recordedContent = new RecordedContent();
        recordedContent.setProfileMsisdn(profile.getMsisdn());
        recordedContent.setServiceId(1);
        recordedContent.setName("recorded content 1");
        recordedContent.setFile("/sample/path/recordedContent1.wav");
        recordedContent.setApprovalStatus(RecordedContent.ApprovalStatus.PENDING.getValue());

        Assert.assertNotEquals(null, recordedContentMapper);
        recordedContentMapper.insertRecordedContent(recordedContent);
        */

        Collection c = new Collection();
        c.setEnabled(true);
        c.setProfileMsisdn(profile.getMsisdn());
        c.setDownloadedContent(downloadedContent);
        //c.setRecordedContent(recordedContent);
        c.setServiceId(downloadedContent.getServiceId());
        //c.setServiceId(recordedContent.getServiceId());

        int id = collectionMapper.insert(c);

        Assert.assertEquals(true, (id > 0));

        return c;

    }

    @Override
    public void cleanupDummy(Collection dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdn() throws Exception {

        Collection dummy = this.prepareDummy();

        List<Collection> selected = collectionMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Collection c) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), c.getProfileMsisdn());
            logger.info(c.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnAndServiceId() throws Exception {

        Collection dummy = this.prepareDummy();

        List<Collection> selected = collectionMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        logger.info(selected.toString());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Collection c) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), c.getProfileMsisdn());
            Assert.assertEquals(dummy.getServiceId(), c.getServiceId());
            logger.info(c.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Collection dummy = this.prepareDummy();

        Collection selected = collectionMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }


    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Collection dummy = this.prepareDummy();

        Collection selected = collectionMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        dummy.setEnabled(false);

        int updated = collectionMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Collection dummyUpdated = collectionMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.isEnabled(), dummyUpdated.isEnabled());

    }

    /*
    @Test
    @Rollback(true)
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
