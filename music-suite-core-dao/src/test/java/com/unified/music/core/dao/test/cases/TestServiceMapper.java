package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.service.Service;
import com.unified.music.core.dao.mapper.ServiceMapper;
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
public class TestServiceMapper implements TestMapper<Service>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ServiceMapper serviceMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Service prepareDummy() throws SQLException {

        Service s = new Service();
        s.setName("channel 1");
        s.setCode("CHANNEL1");
        s.setDescription("this is a description");
        s.setParentService(null);

        /*
        Channel parent = new Channel();
        parent.setName("channel 2");
        parent.setCode("CHANNEL2");

        Assert.assertNotEquals(null, serviceMapper);
        serviceMapper.insertChannel(parent);

        s.setParentChannel(parent);
        */
        s.setEnabled(true);
        s.setShow(true);

        Assert.assertNotEquals(null, serviceMapper);

        int id = serviceMapper.insert(s);

        Assert.assertEquals(true, (id > 0));

        return s;

    }

    @Override
    public void cleanupDummy(Service dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Service> serviceList = serviceMapper.getAll(null, null);

        serviceList.stream().forEach((Service s) -> {
            logger.info(s.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Service dummy = this.prepareDummy();

        Service selected = serviceMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testGetByCode() throws Exception {

        Service dummy = this.prepareDummy();

        Service selected = serviceMapper.getByCode(dummy.getCode());

        Assert.assertEquals(true, dummy.getCode().equals(selected.getCode()));

    }

    /*
    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        List<SystemPara> systemParaList = serviceMapper.getLanguageAll();

        if(systemParaList != null && !systemParaList.isEmpty()){

            SystemPara dummy = systemParaList.get(0);

            dummy.setName("NEWNAME");
            dummy.setDescription("New description");
            dummy.setOwner("NEWOWNER");
            dummy.setValue("2345");
            dummy.setShow(false);

            int updated = serviceMapper.update(dummy);

            Assert.assertEquals(true, (updated > 0));

            SystemPara dummyUpdated = serviceMapper.getLanguageById(dummy.getId());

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

        int deleted = serviceMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = serviceMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
