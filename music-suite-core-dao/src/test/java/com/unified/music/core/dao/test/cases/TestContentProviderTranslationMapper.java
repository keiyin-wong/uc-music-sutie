package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Translation;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.language.Language;
import com.unified.music.core.dao.mapper.ContentProviderMapper;
import com.unified.music.core.dao.mapper.ContentProviderTranslationMapper;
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
public class TestContentProviderTranslationMapper implements TestMapper<ContentProvider>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    ContentProviderTranslationMapper contentProviderTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public ContentProvider prepareDummy() throws SQLException {

        ContentProvider cp = new ContentProvider();
        cp.setId(contentProviderMapper.getNextId());
        cp.setName("Content provider 1");
        cp.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");

        Assert.assertNotEquals(null, contentProviderMapper);

        int id = contentProviderMapper.insert(cp);

        Assert.assertEquals(true, (id > 0));

        return cp;

    }

    @Override
    public void cleanupDummy(ContentProvider dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertContentProviderName() throws Exception {

        ContentProvider cp = this.prepareDummy();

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

        cp.setTranslationList(translationList);

        int rows = contentProviderTranslationMapper.insertByContentProvider(cp);

        Assert.assertEquals(true, (rows > 0));

        ContentProvider updated = contentProviderMapper.getById(cp.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteContentProviderName() throws Exception {

        ContentProvider cp = this.prepareDummy();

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

        cp.setTranslationList(translationList);

        contentProviderTranslationMapper.insertByContentProvider(cp);

        logger.info(cp.toString());

        int rows = contentProviderTranslationMapper.deleteByContentProviderId(cp.getId());

        Assert.assertEquals(true, (rows > 0));

        ContentProvider updated = contentProviderMapper.getById(cp.getId());

        logger.info(updated.toString());

    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = contentProviderMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = contentProviderMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
