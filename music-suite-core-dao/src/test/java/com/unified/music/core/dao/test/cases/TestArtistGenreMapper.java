package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.artist.ArtistGenre;
import com.unified.music.entities.genre.Genre;
import com.unified.music.core.dao.mapper.ArtistGenreMapper;
import com.unified.music.core.dao.mapper.ArtistMapper;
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
import java.util.ArrayList;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestArtistGenreMapper implements TestMapper<Artist>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ArtistMapper artistMapper;

    @Autowired
    GenreMapper genreMapper;

    @Autowired
    ArtistGenreMapper artistGenreMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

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
    public void testInsertArtistGenre() throws Exception {

        Artist a = this.prepareDummy();

        List<ArtistGenre> artistGenreList = new ArrayList<ArtistGenre>();

        ArtistGenre artistGenre = new ArtistGenre();

        Genre g = new Genre();
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
        g.setParentGenreId(null);
        genreMapper.insert(g);

        artistGenre.setGenre(g);

        artistGenreList.add(artistGenre);

        a.setArtistGenreList(artistGenreList);

        int rows = artistGenreMapper.insertByArtist(a);

        Assert.assertEquals(true, (rows > 0));

        Artist updated = artistMapper.getById(a.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteArtistGenre() throws Exception {

        Artist a = this.prepareDummy();

        List<ArtistGenre> artistGenreList = new ArrayList<ArtistGenre>();

        ArtistGenre artistGenre = new ArtistGenre();

        Genre g = new Genre();
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
        g.setParentGenreId(null);
        genreMapper.insert(g);

        artistGenre.setGenre(g);

        artistGenreList.add(artistGenre);

        a.setArtistGenreList(artistGenreList);

        artistGenreMapper.insertByArtist(a);

        logger.info(a.toString());

        int rows = artistGenreMapper.deleteByArtistId(a.getId());

        Assert.assertEquals(true, (rows > 0));

        Artist updated = artistMapper.getById(a.getId());

        logger.info(updated.toString());

    }

    /*
    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        List<SystemPara> systemParaList = albumMapper.getLanguageAll();

        if(systemParaList != null && !systemParaList.isEmpty()){

            SystemPara dummy = systemParaList.get(0);

            dummy.setName("NEWNAME");
            dummy.setDescription("New description");
            dummy.setOwner("NEWOWNER");
            dummy.setValue("2345");
            dummy.setShow(false);

            int updated = albumMapper.update(dummy);

            Assert.assertEquals(true, (updated > 0));

            SystemPara dummyUpdated = albumMapper.getLanguageById(dummy.getId());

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

        int deleted = albumMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = albumMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
