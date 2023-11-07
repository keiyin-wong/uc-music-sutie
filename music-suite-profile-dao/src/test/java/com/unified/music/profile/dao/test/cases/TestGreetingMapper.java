package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.Approvable.ApprovalStatus;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.profile.dao.mapper.GreetingMapper;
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
public class TestGreetingMapper implements TestMapper<Greeting>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    GreetingMapper greetingMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Greeting prepareDummy() throws SQLException {

        Greeting g = new Greeting();
        g.setId(1L);
        g.setProfileMsisdn(11111);
        g.setTransactionId("transactionId123");
        g.setServiceId(1);
        g.setFile("/sample/file/recordedGreeting1.wav");
        g.setApprovalStatus(Greeting.ApprovalStatus.PENDING);
        g.setEnabled(true);

        Assert.assertNotEquals(null, greetingMapper);

        int id = greetingMapper.insert(g);

        Assert.assertEquals(true, (id > 0));

        return g;

    }

    @Override
    public void cleanupDummy(Greeting dummy) throws SQLException {

    }
    
    @Test
    @Rollback(true)
    public void testGetFiltered() throws Exception {

        Greeting dummy = this.prepareDummy();

        List<Greeting> selectedList = greetingMapper.getFiltered(
        		null, 
        		null,
        		null,
        		null,
        		null,
        		null,
        		null,
        		null,
        		null);

        Assert.assertTrue(!selectedList.isEmpty());
        
        Greeting selected = selectedList.get(0);
        
        Assert.assertEquals(dummy.getProfileMsisdn(), selected.getProfileMsisdn());
        Assert.assertEquals(dummy.getServiceId(), selected.getServiceId());

        logger.info(selected.toString());

    }
    
    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnServiceIdAndApprovalStatus() throws Exception {

        Greeting dummy = this.prepareDummy();

        List<Greeting> selectedList = greetingMapper.getAllByProfileMsisdnServiceIdOrApprovalStatus(dummy.getProfileMsisdn(), dummy.getServiceId(), ApprovalStatus.PENDING);

        Assert.assertNotNull(selectedList);
        
        Greeting selected = selectedList.get(0);
        
        Assert.assertTrue(selected != null);
        
        Assert.assertEquals(dummy.getProfileMsisdn(), selected.getProfileMsisdn());
        Assert.assertEquals(dummy.getServiceId(), selected.getServiceId());
        Assert.assertEquals(ApprovalStatus.PENDING.getValue(), selected.getApprovalStatus().getValue());

        logger.info(selected.toString());

    }
    
    @Test
    @Rollback(true)
    public void testGetByTransactionId() throws Exception {

        Greeting dummy = this.prepareDummy();

        Greeting selected = greetingMapper.getByTransactionId(dummy.getTransactionId());

        Assert.assertTrue(selected != null);
        
        Assert.assertEquals(dummy.getTransactionId(), selected.getTransactionId());

        logger.info(selected.toString());

    }
    
    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Greeting dummy = this.prepareDummy();

        Greeting selected = greetingMapper.getById(dummy.getId());

        Assert.assertTrue(selected != null);
        
        Assert.assertEquals(dummy.getId(), selected.getId());

        logger.info(selected.toString());

    }



}
