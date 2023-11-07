package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Translation;
import com.unified.music.entities.genre.Genre;
import com.unified.music.entities.language.Language;
import com.unified.music.core.dao.mapper.GenreMapper;
import com.unified.music.core.dao.mapper.GenreTranslationMapper;
import com.unified.music.core.dao.mapper.LanguageMapper;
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
public class TestGenreTranslationMapper implements TestMapper<Genre>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    GenreMapper genreMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    GenreTranslationMapper genreTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Genre prepareDummy() throws SQLException {

        Genre g = new Genre();
        g.setId(genreMapper.getNextId());
        g.setName("genre 1");
        g.getPrompt().setPromptFile("/sample/path/genre1.wav");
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
    public void testInsertGenreName() throws Exception {

        Genre g = this.prepareDummy();

        List<Translation> translationList = new ArrayList<Translation>();

        Translation translation = new Translation();

        Language l = new Language();
        l.setId(languageMapper.getNextId());
        l.setLanguageCode("ab");
        l.setCountryCode("CD");
        l.setName("Sample Language");
        l.getPrompt().setPromptFile("/sample/path/language1.wav");
        languageMapper.insert(l);

        translation.setLanguage(l);
        translation.setName("0123ABCD");
        translation.getPrompt().setPromptFile("/alternate.wav");

        translationList.add(translation);

        g.setTranslationList(translationList);

        int rows = genreTranslationMapper.insertByGenre(g);

        Assert.assertEquals(true, (rows > 0));

        Genre updated = genreMapper.getById(g.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteGenreName() throws Exception {

        Genre g = this.prepareDummy();

        List<Translation> translationList = new ArrayList<Translation>();

        Translation translation = new Translation();

        Language l = new Language();
        l.setId(languageMapper.getNextId());
        l.setLanguageCode("ab");
        l.setCountryCode("CD");
        l.setName("Sample Language");
        l.getPrompt().setPromptFile("/sample/path/language1.wav");
        languageMapper.insert(l);

        translation.setLanguage(l);
        translation.setName("0123ABCD");
        translation.getPrompt().setPromptFile("/alternate.wav");

        translationList.add(translation);

        g.setTranslationList(translationList);

        genreTranslationMapper.insertByGenre(g);

        logger.info(g.toString());

        int rows = genreTranslationMapper.deleteByGenreId(g.getId());

        Assert.assertEquals(true, (rows > 0));

        Genre updated = genreMapper.getById(g.getId());

        logger.info(updated.toString());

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
