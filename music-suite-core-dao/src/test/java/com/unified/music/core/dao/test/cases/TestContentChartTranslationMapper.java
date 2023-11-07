package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Chart;
import com.unified.music.entities.Translation;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.tag.Tag;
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
public class TestContentChartTranslationMapper implements TestMapper<Chart<Content>>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ContentChartMapper contentChartMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    ContentChartTranslationMapper contentChartTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Chart<Content> prepareDummy() throws SQLException {

        Chart<Content> cc = new Chart<>();
        cc.setId(contentChartMapper.getNextId());
        cc.setName("genre 1");
        cc.getPrompt().setPromptFile("/sample/path/genre1.wav");

        Assert.assertNotEquals(null, contentChartMapper);

        int id = contentChartMapper.insert(cc);

        Assert.assertEquals(true, (id > 0));

        return cc;

    }

    @Override
    public void cleanupDummy(Chart<Content> dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertContentChartName() throws Exception {

        Chart<Content> t = this.prepareDummy();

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

        int rows = contentChartTranslationMapper.insertByContentChart(t);

        Assert.assertEquals(true, (rows > 0));

        Chart<Content> updated = contentChartMapper.getById(t.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteContentChartName() throws Exception {

        Chart<Content> t = this.prepareDummy();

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

        contentChartTranslationMapper.insertByContentChart(t);

        logger.info(t.toString());

        int rows = contentChartTranslationMapper.deleteByContentChartId(t.getId());

        Assert.assertEquals(true, (rows > 0));

        Chart<Content> updated = contentChartMapper.getById(t.getId());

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
