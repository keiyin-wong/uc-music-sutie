package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.wishedcontent.WishedContent;
import com.unified.music.profile.dao.mapper.WishedContentMapper;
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
public class TestWishedContentMapper implements TestMapper<WishedContent>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    WishedContentMapper wishedContentMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public WishedContent prepareDummy() throws SQLException {

        WishedContent wc = new WishedContent();
        wc.setCallerMsisdn(1111111);
        wc.setContentId(1L);
        wc.setServiceId(1);
        wc.setOwnerProfileMsisdn(222222);

        int id = wishedContentMapper.insert(wc);

        Assert.assertEquals(true, (id > 0));

        return wc;

    }

    @Override
    public void cleanupDummy(WishedContent dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByCallerMsisdn() throws Exception {

        WishedContent dummy = this.prepareDummy();

        List<WishedContent> selected = wishedContentMapper.getByCallerMsisdn(dummy.getCallerMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((WishedContent ct) -> {
            Assert.assertEquals(dummy.getCallerMsisdn(), ct.getCallerMsisdn());
            logger.info(ct.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByCallerMsisdnAndServiceId() throws Exception {

        WishedContent dummy = this.prepareDummy();

        List<WishedContent> selected = wishedContentMapper.getByCallerMsisdnAndServiceId(dummy.getCallerMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((WishedContent ct) -> {
            Assert.assertEquals(dummy.getCallerMsisdn(), ct.getCallerMsisdn());
            Assert.assertEquals(dummy.getServiceId(), ct.getServiceId());
            logger.info(ct.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByOwnerProfileMsisdn() throws Exception {

        WishedContent dummy = this.prepareDummy();

        List<WishedContent> selected = wishedContentMapper.getByOwnerProfileMsisdn(dummy.getOwnerProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((WishedContent ct) -> {
            Assert.assertEquals(dummy.getOwnerProfileMsisdn(), ct.getOwnerProfileMsisdn());
            logger.info(ct.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByOwnerProfileMsisdnAndServiceId() throws Exception {

        WishedContent dummy = this.prepareDummy();

        List<WishedContent> selected = wishedContentMapper.getByOwnerProfileMsisdnAndServiceId(dummy.getOwnerProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((WishedContent ct) -> {
            Assert.assertEquals(dummy.getOwnerProfileMsisdn(), ct.getOwnerProfileMsisdn());
            Assert.assertEquals(dummy.getServiceId(), ct.getServiceId());
            logger.info(ct.toString());
        });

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
