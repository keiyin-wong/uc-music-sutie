package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.profile.Profile;
import com.unified.music.profile.dao.mapper.ProfileMapper;
import com.unified.music.profile.dao.test.rules.LogTestRule;
import org.junit.*;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestProfileMapper implements TestMapper<Profile>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ProfileMapper profileMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Profile prepareDummy() throws SQLException {

        Profile p = new Profile();
        p.setMsisdn(1111111);
        p.setPassword("1234");
        p.getLanguage().setId(1L);

        Assert.assertNotEquals(null, profileMapper);

        int id = profileMapper.insert(p);

        Assert.assertEquals(true, (id > 0));

        return p;

    }

    @Override
    public void cleanupDummy(Profile dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByMsisdn() throws Exception {

        Profile dummy = this.prepareDummy();

        Profile selected = profileMapper.getByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(dummy.getMsisdn(), selected.getMsisdn());

        logger.info(selected.toString());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Profile dummy = this.prepareDummy();
        dummy.getLanguage().setId(1L);

        int updated = profileMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Profile dummyUpdated = profileMapper.getByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, dummy.getMsisdn() == dummyUpdated.getMsisdn());
        Assert.assertEquals(true, dummy.getPassword().equals(dummyUpdated.getPassword()));
        Assert.assertEquals(true, dummy.getLanguage().getId() == dummyUpdated.getLanguage().getId());

        logger.info(dummyUpdated.toString());

    }

    @Test
    //@Rollback(true)
    public void testDelete() throws Exception {

        Profile dummy = this.prepareDummy();

        int archived = profileMapper.archive(dummy);

        Assert.assertEquals(true, (archived == 1));

        int deleted = profileMapper.deleteByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, (deleted == 1));

        Profile dummyDeleted = profileMapper.getByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, dummyDeleted == null);

    }


}
