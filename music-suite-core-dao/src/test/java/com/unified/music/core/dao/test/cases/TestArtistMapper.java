package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.artist.Artist;
import com.unified.music.core.dao.mapper.ArtistMapper;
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
public class TestArtistMapper implements TestMapper<Artist>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ArtistMapper artistMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private static int num = 1;

    @Override
    public Artist prepareDummy() throws SQLException {

        Artist a = new Artist();
        a.setId(artistMapper.getNextId());
        a.setName("album 1");
        a.getPrompt().setPromptFile("/sample/path/album1.wav");
        a.setDisplayPosition(1);
        a.setShow(false);

        Assert.assertNotEquals(null, artistMapper);

        int id = artistMapper.insert(a);

        Assert.assertEquals(true, (id > 0));

        return a;

    }

    @Override
    public void cleanupDummy(Artist dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Artist> artistList = artistMapper.getAll(true, true, "alan", true, null, null, null, null);

        artistList.stream().forEach((Artist a) -> {
        	logger.info("===============================num: {}", num);
            logger.info(a.toString());
            num++;
        });

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        Artist dummy = this.prepareDummy();

        Artist selected = artistMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetByName() throws Exception {

        Artist dummy = this.prepareDummy();

        List<Artist> selected = artistMapper.getByName(dummy.getName(), null, null);
        if(!selected.isEmpty()) {
        	Assert.assertEquals(true, selected.get(0).getName().equals(dummy.getName()));
        }
    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testGetFiltered() throws Exception {

        this.prepareDummy();

        List<Artist> artistList = artistMapper.getFiltered(null, null, null, null, true, true, 2, null, null);

        artistList.stream().forEach((Artist a) -> {
        	logger.info("===============================num: {}", num);
            logger.info(a.toString());
            num++;
        });

    }
    
    @Test
    @Rollback(true)
    public void testCountAll() throws Exception {
    	
    	this.prepareDummy();
    	
    	int count = artistMapper.countAll(false, false, null, false, null, 2);
    	
    	logger.info("Total count: {}", count);
    }
    
    @Test
    @Rollback(true)
    public void testCountFiltered() throws Exception {
    	
    	this.prepareDummy();
    	
    	int count = artistMapper.countFiltered(null, "alan", true, true, true, null);
    	
    	logger.info("Total count: {}", count);
    }

    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        Artist dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");
        dummy.setDisplayPosition(3);
        dummy.setShow(false);

        int updated = artistMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Artist dummyUpdated = artistMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));
        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = artistMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = artistMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
