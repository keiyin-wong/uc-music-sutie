package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumGenre;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.AlbumGenreMapper;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.GenreMapper;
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
import java.util.ArrayList;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestAlbumGenreMapper implements TestMapper<Album>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    @Autowired
    GenreMapper genreMapper;

    @Autowired
    AlbumGenreMapper albumGenreMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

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
    public void testInsertAlbumGenre() throws Exception {

        Album a = this.prepareDummy();

        List<AlbumGenre> albumGenreList = new ArrayList<AlbumGenre>();

        AlbumGenre albumGenre = new AlbumGenre();

        Genre g = new Genre();
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
        g.setParentGenreId(null);
        genreMapper.insert(g);

        albumGenre.setGenre(g);

        albumGenreList.add(albumGenre);

        a.setAlbumGenreList(albumGenreList);

        int rows = albumGenreMapper.insertByAlbum(a);

        Assert.assertEquals(true, (rows > 0));

        Album updated = albumMapper.getById(a.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteAlbumGenre() throws Exception {

        Album a = this.prepareDummy();

        List<AlbumGenre> albumGenreList = new ArrayList<AlbumGenre>();

        AlbumGenre albumGenre = new AlbumGenre();

        Genre g = new Genre();
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
        g.setParentGenreId(null);
        genreMapper.insert(g);

        albumGenre.setGenre(g);

        albumGenreList.add(albumGenre);

        a.setAlbumGenreList(albumGenreList);

        albumGenreMapper.insertByAlbum(a);

        logger.info(a.toString());

        int rows = albumGenreMapper.deleteByAlbumId(a.getId());

        Assert.assertEquals(true, (rows > 0));

        Album updated = albumMapper.getById(a.getId());

        logger.info(updated.toString());

    }


}
