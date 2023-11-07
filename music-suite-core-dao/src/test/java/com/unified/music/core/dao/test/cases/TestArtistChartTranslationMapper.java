package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Chart;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.language.Language;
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
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestArtistChartTranslationMapper implements TestMapper<Chart<Artist>>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ArtistChartMapper artistChartMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    ArtistChartTranslationMapper artistChartTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Chart<Artist> prepareDummy() throws SQLException {

        Chart<Artist> cc = new Chart<>();
        cc.setId(artistChartMapper.getNextId());
        cc.setName("genre 1");
        cc.getPrompt().setPromptFile("/sample/path/genre1.wav");

        Assert.assertNotEquals(null, artistChartMapper);

        int id = artistChartMapper.insert(cc);

        Assert.assertEquals(true, (id > 0));

        return cc;

    }

    @Override
    public void cleanupDummy(Chart<Artist> dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertArtistChartName() throws Exception {

        Chart<Artist> t = this.prepareDummy();

        List<Translation> translationList = new ArrayList<Translation>();

        Translation translation = new Translation();

        Language l = new Language();
        l.setId(languageMapper.getNextId());
        l.setLanguageCode("xy");
        l.setCountryCode("XZ");
        l.setName("Sample Language");
        l.getPrompt().setPromptFile("/sample/path/language1.wav");
        languageMapper.insert(l);

        translation.setLanguage(l);
        translation.setName("0123ABCD");
        translation.getPrompt().setPromptFile("/alternate.wav");

        translationList.add(translation);

        t.setTranslationList(translationList);

        int rows = artistChartTranslationMapper.insertByArtistChart(t);

        Assert.assertEquals(true, (rows > 0));

        Chart<Artist> updated = artistChartMapper.getById(t.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteArtistChartName() throws Exception {

        Chart<Artist> t = this.prepareDummy();

        List<Translation> translationList = new ArrayList<Translation>();

        Translation translation = new Translation();

        Language l = new Language();
        l.setId(languageMapper.getNextId());
        l.setLanguageCode("xy");
        l.setCountryCode("XZ");
        l.setName("Sample Language");
        l.getPrompt().setPromptFile("/sample/path/language1.wav");
        languageMapper.insert(l);

        translation.setLanguage(l);
        translation.setName("0123ABCD");
        translation.getPrompt().setPromptFile("/alternate.wav");

        translationList.add(translation);

        t.setTranslationList(translationList);

        artistChartTranslationMapper.insertByArtistChart(t);

        logger.info(t.toString());

        int rows = artistChartTranslationMapper.deleteByArtistChartId(t.getId());

        Assert.assertEquals(true, (rows > 0));

        Chart<Artist> updated = artistChartMapper.getById(t.getId());

        logger.info(updated.toString());

    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = tagMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = tagMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
