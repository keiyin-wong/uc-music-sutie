package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.Renewal;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.profile.Profile;
import com.unified.music.profile.dao.mapper.DownloadedBundleMapper;
import com.unified.music.profile.dao.mapper.DownloadedBundleRenewalMapper;
import com.unified.music.profile.dao.mapper.ProfileMapper;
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
public class TestDownloadedBundleRenewalMapper implements TestMapper<DownloadedBundle>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    DownloadedBundleMapper downloadedBundleMapper;

    @Autowired
    DownloadedBundleRenewalMapper downloadedBundleRenewalMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public DownloadedBundle prepareDummy() throws SQLException{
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

    public DownloadedBundle prepareDummy(boolean insert, Profile profile) throws SQLException {

        if(profile == null){
            profile = this.prepareProfile();
        }

        DownloadedBundle db = new DownloadedBundle();
        db.setProfileMsisdn(profile.getMsisdn());
        db.getBundle().setId(1L);
        db.setActivationStatus(DownloadedBundle.ActivationStatus.INACTIVE);
        db.setDownloadDate(new Date());
        db.setDownloadChannel("CHANNEL1");
        db.getDownloadPrice().setId(1L);
        db.setDownloadPriceDescription("AAA");
        db.setDownloadPriceValue(111);
        db.getRenewalPrice().setId(1L);
        db.setDayLifecycle(11);
        db.setExpiryDate(new Date());

        if(insert){
            int id = downloadedBundleMapper.insert(db);
            Assert.assertEquals(true, (id > 0));
        }

        return db;

    }

    @Override
    public void cleanupDummy(DownloadedBundle dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertDownloadedBundleRenewal() throws Exception {

        DownloadedBundle db = this.prepareDummy();

        List<Renewal> renewalList = new ArrayList<Renewal>();

        Renewal renewal = new Renewal();

        renewal.setRenewalDate(new Date());
        renewal.setRenewalChannel("CHANNEL1");
        renewal.getRenewalPrice().setId(1L);
        renewal.setRenewalPriceDescription("AAA");
        renewal.setRenewalPriceValue(111);
        renewal.setErrorCode(Renewal.ErrorCode.SUCCESS.getValue());

        renewalList.add(renewal);

        db.setRenewalList(renewalList);

        int rows = downloadedBundleRenewalMapper.insertByDownloadedBundle(db);

        Assert.assertEquals(true, (rows > 0));

        DownloadedBundle updated = downloadedBundleMapper.getByProfileMsisdnAndId(db.getProfileMsisdn(), db.getId());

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
