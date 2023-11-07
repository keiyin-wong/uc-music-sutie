package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Translation;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.tag.Tag;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.core.dao.mapper.TagMapper;
import com.unified.music.core.dao.mapper.TagTranslationMapper;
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
public class TestTagTranslationMapper implements TestMapper<Tag>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    TagMapper tagMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    TagTranslationMapper tagTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Tag prepareDummy() throws SQLException {

        Tag t = new Tag();
        t.setId(tagMapper.getNextId());
        t.setName("genre 1");
        t.getPrompt().setPromptFile("/sample/path/genre1.wav");
        t.setDisplayPosition(null);
        t.setShow(true);

        Assert.assertNotEquals(null, tagMapper);

        int id = tagMapper.insert(t);

        Assert.assertEquals(true, (id > 0));

        return t;

    }

    @Override
    public void cleanupDummy(Tag dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertTagName() throws Exception {

        Tag t = this.prepareDummy();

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

        t.setTranslationList(translationList);

        int rows = tagTranslationMapper.insertByTag(t);

        Assert.assertEquals(true, (rows > 0));

        Tag updated = tagMapper.getById(t.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteTagName() throws Exception {

        Tag t = this.prepareDummy();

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

        t.setTranslationList(translationList);

        tagTranslationMapper.insertByTag(t);

        logger.info(t.toString());

        int rows = tagTranslationMapper.deleteByTagId(t.getId());

        Assert.assertEquals(true, (rows > 0));

        Tag updated = tagMapper.getById(t.getId());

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
