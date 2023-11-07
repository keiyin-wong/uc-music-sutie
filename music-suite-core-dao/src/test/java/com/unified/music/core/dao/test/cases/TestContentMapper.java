package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.ContentProviderMapper;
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
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestContentMapper implements TestMapper<Content>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    @Autowired
    ContentMapper contentMapper;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private static int num = 1;

    @Override
    public Content prepareDummy() throws SQLException {

        Content c = new Content();
        c.setId(contentMapper.getNextId());
        c.setName("content 400");
        c.getPrompt().setPromptFile("/sample/path/content1.wav");
        c.setDeactivationDate(null);
        c.setDisplayPosition(1);
        c.setShow(true);
        c.setIsrcCode(null);
        c.setDownloadCounter(0);
        

        ContentProvider cp = new ContentProvider();
        cp.setName("content provider 400");
        cp.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");
        cp.setIsTrustedCp(1);
        cp.setId(c.getId());

        Assert.assertNotEquals(null, contentProviderMapper);
        contentProviderMapper.insert(cp);

        c.setContentProvider(cp);

        Album a = new Album();
        a.setName("album 400");
        a.getPrompt().setPromptFile("/sample/path/album1.wav");
        a.setYearReleased(1976);
        a.setDisplayPosition(1);
        a.setShow(false);
        a.setContentProviderId(Integer.parseInt(cp.getId().toString()));

        RecordLabel rl = new RecordLabel();
        rl.setName("record label 400");
        rl.getPrompt().setPromptFile("/sample/path/recordLabel1.wav");
        rl.setContentProviderId(Integer.parseInt(c.getId().toString()));

        Assert.assertNotEquals(null, recordLabelMapper);
        recordLabelMapper.insert(rl);

        a.setRecordLabel(rl);

        Assert.assertNotEquals(null, albumMapper);
        albumMapper.insert(a);

        c.setAlbumList(Arrays.asList(a));

        int id = contentMapper.insert(c);

        Assert.assertEquals(true, (id > 0));

        return c;

    }

    @Override
    public void cleanupDummy(Content dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Content> contentList = contentMapper.getAll(true, false, false, 2, null, null);

        contentList.stream().forEach((Content c) -> {
        	logger.info("===============================num: {}", num);
            logger.info(c.toString());
            num++;
        });

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testGetFiltered() throws Exception {

        this.prepareDummy();

        List<Content> contentList = contentMapper.getFiltered(null, null, "you", false, null, false, 2, null, false, false, null, null);

        contentList.stream().forEach((Content c) -> {
        	logger.info("===============================num: {}", num);
            logger.info(c.toString());
            num++;
        });

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountAll() throws Exception {
    	
    	this.prepareDummy();
    	
    	int count = contentMapper.countAll(false, false, false, 2);
    	
    	logger.info("Total count: {}", count);
    }

    @Test
    @Rollback(true)
    @Ignore
    public void testCountFiltered() throws Exception {
    	
    	this.prepareDummy();
    	
    	int count = contentMapper.countFiltered(null, null, null, false, null, false, 2, null, false, false);
    	
    	logger.info("Total count: {}", count);
    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        Content dummy = this.prepareDummy();

        Content selected = contentMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        Content dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");
        dummy.setDeactivationDate(new Date());
        dummy.setDisplayPosition(33);
        dummy.setShow(false);
        dummy.setIsrcCode("CODE");

        int updated = contentMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Content dummyUpdated = contentMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));
        Assert.assertEquals(true, dummy.getApprovalStatus() == dummyUpdated.getApprovalStatus());
        //Assert.assertEquals(true, dummy.getDeactivationDate().equals(dummyUpdated.getDeactivationDate()));
        Assert.assertEquals(true, dummy.getDisplayPosition() == dummyUpdated.getDisplayPosition());
        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());
        Assert.assertEquals(true, dummy.getIsrcCode().equals(dummyUpdated.getIsrcCode()));

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testUpdateDownloadCounter() throws Exception {

        Content dummy = this.prepareDummy();

        dummy.setId((long) 2);

        int updated = contentMapper.updateDownloadCounter(dummy.getId());
        logger.info("download counter updated with {} rows", updated);

    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = albumMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = albumMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
