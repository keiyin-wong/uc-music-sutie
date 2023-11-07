package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.profile.Profile;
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
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestCallerListMapper implements TestMapper<CallerList>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    CallerListMapper callerListMapper;

    @Autowired
    ProfileMapper profileMapper;

    @Autowired
    RecordedContentMapper recordedContentMapper;

    @Autowired
    CollectionMapper collectionMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;

    @Autowired
    CallerGroupMapper callerGroupMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public CallerList prepareDummy() throws SQLException {

        CallerList rcl = new CallerList();
        rcl.setProfileMsisdn(11111);
        rcl.setCallerName("caller list 1");
        rcl.setCallerMsisdn(11111);
        rcl.setEnabled(false);
        rcl.setGreetingEnabled(false);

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

        rcl.setCollection(c);
        rcl.setKeymap(null);
        rcl.setSchedule(null);

        int id = callerListMapper.insert(rcl);

        Assert.assertEquals(true, (id > 0));

        return rcl;

    }

    @Override
    public void cleanupDummy(CallerList dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdn() throws Exception {

        CallerList dummy = this.prepareDummy();

        List<CallerList> selected = callerListMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((CallerList cl) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), cl.getProfileMsisdn());
            logger.info(cl.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnAndServiceId() throws Exception {

        CallerList dummy = this.prepareDummy();

        List<CallerList> selected = callerListMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((CallerList cl) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), cl.getProfileMsisdn());
            Assert.assertEquals(dummy.getServiceId(), cl.getServiceId());
            logger.info(cl.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        CallerList dummy = this.prepareDummy();

        CallerList selected = callerListMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        CallerList dummy = this.prepareDummy();

        CallerList selected = callerListMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        dummy.setEnabled(false);
        dummy.setGreetingEnabled(true);

        int updated = callerListMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        CallerList dummyUpdated = callerListMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.isEnabled(), dummyUpdated.isEnabled());
        Assert.assertEquals(dummy.isGreetingEnabled(), dummyUpdated.isGreetingEnabled());

    }

    @Test
    @Rollback(true)
    public void testAssignCallerListToCallerGroup() throws Exception {

        CallerList dummy = this.prepareDummy();

        CallerGroup callerGroup = new CallerGroup();
        callerGroup.setProfileMsisdn(11111);
        callerGroup.setName("caller group 1");
        callerGroup.setEnabled(false);
        callerGroup.setServiceId(1);
        callerGroup.setGreetingEnabled(false);

        callerGroupMapper.insert(callerGroup);

        callerGroup.setCallerListList(Arrays.asList(dummy));

        int updated = callerListMapper.assignCallerGroup(callerGroup);

        Assert.assertEquals(true, (updated > 0));

        CallerGroup callerGroupUpdated = callerGroupMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), callerGroup.getId());

        Assert.assertEquals(true, !callerGroupUpdated.getCallerListList().stream()
                .filter((CallerList cl) -> cl.getId() == dummy.getId()).collect(Collectors.toList()).isEmpty());

        logger.info(callerGroupUpdated.toString());

    }


    @Test
    @Rollback(true)
    public void testUnassignCallerListFromCallerGroup() throws Exception {

        CallerList dummy = this.prepareDummy();

        CallerGroup callerGroup = new CallerGroup();
        callerGroup.setProfileMsisdn(11111);
        callerGroup.setName("caller group 1");
        callerGroup.setEnabled(false);
        callerGroup.setServiceId(1);
        callerGroup.setGreetingEnabled(false);

        callerGroupMapper.insert(callerGroup);

        callerGroup.setCallerListList(Arrays.asList(dummy));

        int updated = callerListMapper.assignCallerGroup(callerGroup);

        CallerGroup callerGroupUpdated = callerGroupMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), callerGroup.getId());

        logger.info(callerGroupUpdated.toString());

        updated = callerListMapper.unassignCallerGroup(callerGroup);

        callerGroupUpdated = callerGroupMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), callerGroup.getId());

        Assert.assertEquals(true, callerGroupUpdated.getCallerListList().stream()
                .filter((CallerList cl) -> cl.getId() == dummy.getId()).collect(Collectors.toList()).isEmpty());

        logger.info(callerGroupUpdated.toString());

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
