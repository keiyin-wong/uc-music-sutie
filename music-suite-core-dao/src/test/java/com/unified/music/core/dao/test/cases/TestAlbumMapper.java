package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.AlbumMapper;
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
public class TestAlbumMapper implements TestMapper<Album>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private static int num = 1;

    @Override
    public Album prepareDummy() throws SQLException {

        Album a = new Album();
        a.setId(albumMapper.getNextId());
        a.setName("album 1");
        a.getPrompt().setPromptFile("/sample/path/album1.wav");
        a.setYearReleased(1976);
        a.setDisplayPosition(1);
        a.setShow(false);

        RecordLabel rl = new RecordLabel();
        rl.setName("record label 1");
        rl.getPrompt().setPromptFile("/sample/path/recordLabel1.wav");

        Assert.assertNotEquals(null, recordLabelMapper);
        recordLabelMapper.insert(rl);

        a.setRecordLabel(rl);

        Assert.assertNotEquals(null, albumMapper);

        int id = albumMapper.insert(a);

        Assert.assertEquals(true, (id > 0));

        return a;

    }

    @Override
    public void cleanupDummy(Album dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Album> albumList = albumMapper.getAll(true, true, null, true, null, 2, null, null);

        albumList.stream().forEach((Album a) -> {
        	logger.info("==================num : {}", num);
            logger.info(a.toString());
            num++;
        });

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        Album dummy = this.prepareDummy();

        Album selected = albumMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }
    


    @Test
    @Rollback(true)
    @Ignore
    public void testGetFiltered() throws Exception {

        this.prepareDummy();

        List<Album> albumList = albumMapper.getFiltered(null, true, true, true, true, 2, null, null);

        albumList.stream().forEach((Album a) -> {
        	logger.info("==============================num : {}", num);
            logger.info(a.toString());
            num++;
        });

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountAll() throws Exception {
    	
    	this.prepareDummy();

        int count = albumMapper.countAll(true, true, "cinta", true, null, 2);
        
        logger.info("Total count: {}", count);
    } 
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountFiltered() throws Exception {
    	
    	this.prepareDummy();

        int count = albumMapper.countFiltered(null, null, null, false, 2);
        
        logger.info("Total count: {}", count);
    } 
    
    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        Album dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");
        dummy.setYearReleased(2000);
        dummy.setDisplayPosition(3);
        dummy.setShow(true);

        int updated = albumMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Album dummyUpdated = albumMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));
        Assert.assertEquals(true, dummy.getYearReleased() == dummy.getYearReleased());
        Assert.assertEquals(true, dummy.getDisplayPosition() == dummy.getDisplayPosition());
        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());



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
