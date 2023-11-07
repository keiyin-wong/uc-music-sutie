package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.systemparameter.SystemParameter;
import com.unified.music.core.dao.mapper.SystemParameterMapper;
import com.unified.music.core.dao.test.rules.LogTestRule;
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
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestSystemParameterMapper implements TestMapper<SystemParameter>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    SystemParameterMapper systemParaMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public SystemParameter prepareDummy() throws SQLException {

        /*
        SystemPara sp = new SystemPara();
        sp.setName("TEST");
        sp.setDescription("");
        sp.setOwner("TESTER");
        sp.setValue("1234");
        sp.setExtendedParameter(null);
        sp.setShow(true);

        Assert.assertNotEquals(null, systemParaMapper);

        int id = systemParaMapper.insert(sp);

        Assert.assertEquals(true, (id > 0));

        return sp;
        */

        return null;

    }

    @Override
    public void cleanupDummy(SystemParameter dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        List<SystemParameter> systemParameterList = systemParaMapper.getAll(null, null);

        systemParameterList.stream().forEach((SystemParameter s) -> {
            logger.info(s.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        List<SystemParameter> systemParameterList = systemParaMapper.getAll(null, null);

        if(systemParameterList != null && !systemParameterList.isEmpty()){

            SystemParameter dummy = systemParameterList.get(0);

            SystemParameter selected = systemParaMapper.getById(dummy.getId());

            Assert.assertEquals(dummy.getId(), selected.getId());

        }

    }

    @Test
    @Rollback(true)
    public void testGetByName() throws Exception {

        List<SystemParameter> systemParameterList = systemParaMapper.getAll(null, null);

        if(systemParameterList != null && !systemParameterList.isEmpty()){

            SystemParameter dummy = systemParameterList.get(0);

            SystemParameter selected = systemParaMapper.getByName(dummy.getName());

            Assert.assertEquals(dummy.getId(), selected.getId());
            Assert.assertEquals(dummy.getName(), selected.getName());

        }

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        List<SystemParameter> systemParameterList = systemParaMapper.getAll(null, null);

        if(systemParameterList != null && !systemParameterList.isEmpty()){

            SystemParameter dummy = systemParameterList.get(0);

            dummy.setName("NEWNAME");
            dummy.setDescription("New description");
            dummy.setOwner("NEWOWNER");
            dummy.setValue("2345");
            dummy.setShow(false);

            int updated = systemParaMapper.update(dummy);

            Assert.assertEquals(true, (updated > 0));

            SystemParameter dummyUpdated = systemParaMapper.getById(dummy.getId());

            Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
            Assert.assertEquals(true, dummy.getDescription().equals(dummyUpdated.getDescription()));
            Assert.assertEquals(true, dummy.getOwner().equals(dummyUpdated.getOwner()));
            Assert.assertEquals(true, dummy.getValue().equals(dummyUpdated.getValue()));
            Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());

        }



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = systemParaMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = systemParaMapper.getSystemParaById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
