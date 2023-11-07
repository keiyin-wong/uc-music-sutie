package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Translation;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.core.dao.mapper.RecordLabelMapper;
import com.unified.music.core.dao.mapper.RecordLabelTranslationMapper;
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
public class TestRecordLabelTranslationMapper implements TestMapper<RecordLabel>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    RecordLabelTranslationMapper recordLabelTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public RecordLabel prepareDummy() throws SQLException {

        RecordLabel rl = new RecordLabel();
        rl.setId(recordLabelMapper.getNextId());
        rl.setName("record label 1");
        rl.getPrompt().setPromptFile("/sample/path/recordLabel1.wav");

        Assert.assertNotEquals(null, recordLabelMapper);

        int id = recordLabelMapper.insert(rl);

        Assert.assertEquals(true, (id > 0));

        return rl;

    }

    @Override
    public void cleanupDummy(RecordLabel dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertRecordLabelName() throws Exception {

        RecordLabel rl = this.prepareDummy();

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

        rl.setTranslationList(translationList);

        int rows = recordLabelTranslationMapper.insertByRecordLabel(rl);

        Assert.assertEquals(true, (rows > 0));

        RecordLabel updated = recordLabelMapper.getById(rl.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteRecordLabelName() throws Exception {

        RecordLabel rl = this.prepareDummy();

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

        rl.setTranslationList(translationList);

        recordLabelTranslationMapper.insertByRecordLabel(rl);

        logger.info(rl.toString());

        int rows = recordLabelTranslationMapper.deleteByRecordLabelId(rl.getId());

        Assert.assertEquals(true, (rows > 0));

        RecordLabel updated = recordLabelMapper.getById(rl.getId());

        logger.info(updated.toString());

    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = recordLabelMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = recordLabelMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
