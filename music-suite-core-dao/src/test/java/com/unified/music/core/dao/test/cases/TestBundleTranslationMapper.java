package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Translation;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.price.Price;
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
public class TestBundleTranslationMapper implements TestMapper<Bundle>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    PriceMapper priceMapper;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    @Autowired
    BundleMapper bundleMapper;

    @Autowired
    LanguageMapper languageMapper;

    @Autowired
    BundleTranslationMapper bundleTranslationMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Bundle prepareDummy() throws SQLException {

        Bundle b = new Bundle();
        b.setId(bundleMapper.getNextId());
        b.setName("bundle 1");
        b.getPrompt().setPromptFile("/sample/path/bundle1.wav");
        b.setDeactivationDate(null);
        b.setCharged(false);
        b.setRenewable(false);
        b.setRedemptionPoint(null);

        Price dp = new Price();
        dp.setName("download price");
        dp.setDescription("this is a description");
        dp.setValue(100);
        dp.setExternalId("DOWNLOAD");
        dp.setEnabled(true);

        Assert.assertNotEquals(null, priceMapper);
        priceMapper.insert(dp);

        b.setDownloadPrice(dp);

        Price rp = new Price();
        rp.setName("renewal price");
        rp.setDescription("this is a description");
        rp.setValue(100);
        rp.setExternalId("RENEWAL");
        rp.setEnabled(true);

        Assert.assertNotEquals(null, priceMapper);
        priceMapper.insert(rp);

        b.setRenewalPrice(rp);

        b.setDayLifecycle(0);
        b.setDisplayPosition(null);
        b.setShow(false);

        ContentProvider cp = new ContentProvider();
        cp.setName("content provider 1");
        cp.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");

        Assert.assertNotEquals(null, contentProviderMapper);
        contentProviderMapper.insert(cp);

        b.setContentProvider(cp);

        int id = bundleMapper.insert(b);

        Assert.assertEquals(true, (id > 0));

        return b;

    }

    @Override
    public void cleanupDummy(Bundle dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertBundleName() throws Exception {

        Bundle b = this.prepareDummy();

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

        b.setTranslationList(translationList);

        int rows = bundleTranslationMapper.insertByBundle(b);

        Assert.assertEquals(true, (rows > 0));

        Bundle updated = bundleMapper.getById(b.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteBundleName() throws Exception {

        Bundle b = this.prepareDummy();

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

        b.setTranslationList(translationList);

        bundleTranslationMapper.insertByBundle(b);

        logger.info(b.toString());

        int rows = bundleTranslationMapper.deleteByBundleId(b.getId());

        Assert.assertEquals(true, (rows > 0));

        Bundle updated = bundleMapper.getById(b.getId());

        logger.info(updated.toString());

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
