package com.unified.music.security.dao.test.cases;

import com.unified.music.entities.AccessAudit;
import com.unified.music.entities.contentmanageraccess.ContentManagerAccess;
import com.unified.music.security.dao.mapper.ContentManagerAccessMapper;
import com.unified.music.security.dao.mapper.ContentManagerAccessAuditMapper;
import com.unified.music.security.dao.test.rules.LogTestRule;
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
import java.util.List;
import java.util.UUID;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicSecurityTransactionManager")
@Ignore
public class TestContentManagerAccessAuditMapper implements TestMapper<ContentManagerAccess> {

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ContentManagerAccessMapper contentManagerAccessMapper;

    @Autowired
    ContentManagerAccessAuditMapper contentManagerAccessAuditMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public ContentManagerAccess prepareDummy() throws SQLException{

        ContentManagerAccess cma = new ContentManagerAccess();
        cma.setUsername("abc");

        int id = contentManagerAccessMapper.insert(cma);
        Assert.assertEquals(true, (id > 0));

        return cma;

    }

    @Override
    public void cleanupDummy(ContentManagerAccess dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertContentManagerAccessAudit() throws Exception {

        ContentManagerAccess cma = this.prepareDummy();

        List<AccessAudit> accessAuditList = new ArrayList<AccessAudit>();

        AccessAudit accessAudit = new AccessAudit();

        accessAudit.setIpAddress("localhost");
        accessAudit.setPathVisited("/");
        accessAudit.setRemark("some remark");

        accessAuditList.add(accessAudit);

        cma.setAccessAuditList(accessAuditList);

        int rows = contentManagerAccessAuditMapper.insertByContentManagerAccess(cma);

        Assert.assertEquals(true, (rows > 0));

        ContentManagerAccess updated = contentManagerAccessMapper.getByUsername(cma.getUsername());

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
