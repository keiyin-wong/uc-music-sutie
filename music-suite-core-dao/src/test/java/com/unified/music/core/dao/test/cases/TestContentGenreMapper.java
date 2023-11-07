package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentGenre;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.*;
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
import java.util.Arrays;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestContentGenreMapper implements TestMapper<Content>{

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

    @Autowired
    GenreMapper genreMapper;

    @Autowired
    ContentGenreMapper contentGenreMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Content prepareDummy() throws SQLException {

        Content c = new Content();
        c.setName("content 1");
        c.getPrompt().setPromptFile("/sample/path/content1.wav");
        c.setDeactivationDate(null);
        c.setDisplayPosition(null);
        c.setShow(true);
        c.setIsrcCode(null);

        ContentProvider cp = new ContentProvider();
        cp.setName("content provider 1");
        cp.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");

        Assert.assertNotEquals(null, contentProviderMapper);
        contentProviderMapper.insert(cp);

        c.setContentProvider(cp);

        Album a = new Album();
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
    public void testInsertContentGenre() throws Exception {

        Content c = this.prepareDummy();

        List<ContentGenre> contentGenreList = new ArrayList<ContentGenre>();

        ContentGenre contentGenre = new ContentGenre();

        Genre g = new Genre();
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
        g.setParentGenreId(null);
        genreMapper.insert(g);

        contentGenre.setGenre(g);

        contentGenreList.add(contentGenre);

        c.setContentGenreList(contentGenreList);

        int rows = contentGenreMapper.insertByContent(c);

        Assert.assertEquals(true, (rows > 0));

        Content updated = contentMapper.getById(c.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteContentGenre() throws Exception {

        Content c = this.prepareDummy();

        List<ContentGenre> contentGenreList = new ArrayList<ContentGenre>();

        ContentGenre contentGenre = new ContentGenre();

        Genre g = new Genre();
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
        g.setParentGenreId(null);
        genreMapper.insert(g);

        contentGenre.setGenre(g);

        contentGenreList.add(contentGenre);

        c.setContentGenreList(contentGenreList);

        contentGenreMapper.insertByContent(c);

        logger.info(c.toString());

        int rows = contentGenreMapper.deleteByContentId(c.getId());

        Assert.assertEquals(true, (rows > 0));

        Content updated = contentMapper.getById(c.getId());

        logger.info(updated.toString());

    }


}
