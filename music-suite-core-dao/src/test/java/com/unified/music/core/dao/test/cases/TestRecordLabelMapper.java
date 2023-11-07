package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.RecordLabelMapper;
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
public class TestRecordLabelMapper implements TestMapper<RecordLabel>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public RecordLabel prepareDummy() throws SQLException {

        RecordLabel rl = new RecordLabel();
        rl.setId(recordLabelMapper.getNextId());
        rl.setName("record label 1");
        rl.getPrompt().setPromptFile("/sample/path/recordLabel1.wav");
        rl.setContentProviderId(999);

        Assert.assertNotEquals(null, recordLabelMapper);

        int id = recordLabelMapper.insert(rl);

        Assert.assertEquals(true, (id > 0));

        return rl;

    }

    @Override
    public void cleanupDummy(RecordLabel dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<RecordLabel> recordLabelList = recordLabelMapper.getAll(2, null, null);

        recordLabelList.stream().forEach((RecordLabel rl) -> {
            logger.info(rl.toString());
        });

    }    
    
    @Test
    @Rollback(true)
    @Ignore
    public void testGetFiltered() throws Exception {

        this.prepareDummy();

        List<RecordLabel> recordLabelList = recordLabelMapper.getFiltered("TEST", 2, null, null);

        recordLabelList.stream().forEach((RecordLabel rl) -> {
            logger.info(rl.toString());
        });
    } 
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountAll() throws Exception {
    	
    	this.prepareDummy();

        int count = recordLabelMapper.countAll(2);
        
        logger.info("Total count: {}", count);
    } 
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountFiltered() throws Exception {
    	
    	this.prepareDummy();

        int count = recordLabelMapper.countFiltered("TEST", 2);
        
        logger.info("Total count: {}", count);
    } 

    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        RecordLabel dummy = this.prepareDummy();

        RecordLabel selected = recordLabelMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        RecordLabel dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");

        int updated = recordLabelMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        RecordLabel dummyUpdated = recordLabelMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = recordLabelMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = recordLabelMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
