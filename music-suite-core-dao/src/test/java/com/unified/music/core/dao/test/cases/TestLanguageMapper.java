package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.language.Language;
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
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestLanguageMapper implements TestMapper<Language>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    LanguageMapper languageMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Language prepareDummy() throws SQLException {

        Language l = new Language();
        l.setId(languageMapper.getNextId());
        l.setLanguageCode("ab");
        l.setCountryCode("CD");
        l.setName("Sample Language");
        l.getPrompt().setPromptFile("/sample/path/language1.wav");

        Assert.assertNotEquals(null, languageMapper);

        int id = languageMapper.insert(l);

        Assert.assertEquals(true, (id > 0));

        return l;

    }

    @Override
    public void cleanupDummy(Language dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Language> languageList = languageMapper.getAll(null, null);

        languageList.stream().forEach((Language l) -> {
            logger.info(l.toString());
        });

    }

    /*
    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Language dummy = this.prepareDummy();

        Language selected = languageMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testGetByLanguageCodeAndCountryCode() throws Exception {

        Language dummy = this.prepareDummy();

        Language selected = languageMapper.getLanguageByLanguageCodeAndCountryCode(dummy.getLanguageCode(), dummy.getCountryCode());

        Assert.assertEquals(dummy.getLanguageCode(), selected.getLanguageCode());
        Assert.assertEquals(dummy.getCountryCode(), selected.getCountryCode());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Language dummy = this.prepareDummy();

        Language selected = languageMapper.getLanguageById(dummy.getId());

        dummy.setName("New Name");
        dummy.setPromptFile("/sample/path/newName1.wav");

        int updated = languageMapper.updateLanguage(dummy);

        Assert.assertEquals(true, (updated > 0));

        Language dummyUpdated = languageMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));



    }
    */

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = languageMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = languageMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
