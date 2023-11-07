package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.core.dao.mapper.ContentProviderMapper;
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
public class TestContentProviderMapper implements TestMapper<ContentProvider>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public ContentProvider prepareDummy() throws SQLException {

        ContentProvider cp = new ContentProvider();
        cp.setId(contentProviderMapper.getNextId());
        cp.setName("Content provider 1");
        cp.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");
        cp.setCpCode("abcd");
        cp.setIsTrustedCp(1);

        Assert.assertNotEquals(null, contentProviderMapper);

        int id = contentProviderMapper.insert(cp);

        Assert.assertEquals(true, (id > 0));

        return cp;

    }

    @Override
    public void cleanupDummy(ContentProvider dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<ContentProvider> contentProviderList = contentProviderMapper.getAll(null, null);

        contentProviderList.stream().forEach((ContentProvider cp) -> {
            logger.info(cp.toString());
        });

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        ContentProvider dummy = this.prepareDummy();

        ContentProvider selected = contentProviderMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testInsert() throws Exception {
    	
    	ContentProvider dummy = new ContentProvider();
    	
    	  dummy.setId(contentProviderMapper.getNextId());
		  dummy.setName("ggg");
		  dummy.getPrompt().setPromptFile("/sample/path/ggg.wav");
		  dummy.setCpCode("dcba"); 
		  dummy.setIsTrustedCp(1);
		  
		  int inserted = contentProviderMapper.insert(dummy);
		  
		  Assert.assertEquals(true, (inserted > 0));
		  
		  if(inserted > 0) { logger.info("Inserted: {}", dummy.toString());}

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        ContentProvider dummy = this.prepareDummy();

        dummy.setId((long) 8);
        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");

        int updated = contentProviderMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        ContentProvider dummyUpdated = contentProviderMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = contentProviderMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = contentProviderMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
