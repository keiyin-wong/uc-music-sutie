package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.genre.Genre;
import com.unified.music.core.dao.mapper.GenreMapper;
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
public class TestGenreMapper implements TestMapper<Genre>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    GenreMapper genreMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Genre prepareDummy() throws SQLException {

        Genre g = new Genre();
        g.setId(genreMapper.getNextId());
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");

        logger.info("prepare dummy: "+g.toString());

        //g.setParentGenre(null);

        Genre parent = new Genre();
        parent.setName("genre 2");
        parent.getPrompt().setPromptFile("/sample/path/genre2.wav");

        Assert.assertNotEquals(null, genreMapper);
        genreMapper.insert(parent);

        g.setParentGenreId(1L);
        g.setDisplayPosition(null);
        g.setShow(true);

        Assert.assertNotEquals(null, genreMapper);

        int id = genreMapper.insert(g);

        Assert.assertEquals(true, (id > 0));

        return g;

    }

    @Override
    public void cleanupDummy(Genre dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Genre> genreList = genreMapper.getAll(null, null);

        genreList.stream().forEach((Genre g) -> {
            logger.info(g.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Genre dummy = this.prepareDummy();

        Genre selected = genreMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testGetByName() throws Exception {

        Genre dummy = this.prepareDummy();

        Genre selected = genreMapper.getByName(dummy.getName());

        Assert.assertEquals(true, selected.getName().equals(dummy.getName()));

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Genre dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");
        dummy.setShow(false);

        int updated = genreMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Genre dummyUpdated = genreMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));
        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = genreMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = genreMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
