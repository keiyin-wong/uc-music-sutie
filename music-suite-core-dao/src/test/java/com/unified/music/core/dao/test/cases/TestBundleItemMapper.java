package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleItem;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.service.Service;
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
public class TestBundleItemMapper implements TestMapper<Bundle>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    PriceMapper priceMapper;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    ContentMapper contentMapper;

    @Autowired
    BundleMapper bundleMapper;

    @Autowired
    ServiceMapper serviceMapper;

    @Autowired
    BundleItemMapper bundleContentMapper;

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
    public void testInsertBundleItem() throws Exception {

        Bundle b = this.prepareDummy();

        List<BundleItem> bundleItemList = new ArrayList<BundleItem>();

        BundleItem bundleItem = new BundleItem();
        bundleItem.setDefaultItem(true);

        Content content = new Content();
        content.setName("content 1");
        content.getPrompt().setPromptFile("/sample/path/content1.wav");
        content.setDeactivationDate(null);
        content.setDisplayPosition(1);
        content.setShow(true);
        content.setIsrcCode(null);

        ContentProvider contentProvider = new ContentProvider();
        contentProvider.setName("content provider 1");
        contentProvider.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");

        Assert.assertNotEquals(null, contentProviderMapper);
        contentProviderMapper.insert(contentProvider);

        content.setContentProvider(contentProvider);

        Album album = new Album();
        album.setName("album 1");
        album.getPrompt().setPromptFile("/sample/path/album1.wav");
        album.setYearReleased(1976);
        album.setDisplayPosition(1);
        album.setShow(false);

        Assert.assertNotEquals(null, albumMapper);
        albumMapper.insert(album);

        
        content.setAlbumList(Arrays.asList(album));

        Assert.assertNotEquals(null, contentMapper);
        contentMapper.insert(content);

        bundleItem.setContent(content);

        Service service = new Service();
        service.setName("channel 1");
        service.setCode("CHANNEL1");
        service.setDescription("this is a description");
        service.setParentService(null);
        service.setEnabled(true);
        service.setShow(true);

        Assert.assertNotEquals(null, serviceMapper);
        serviceMapper.insert(service);

        bundleItem.setService(service);

        bundleItemList.add(bundleItem);

        b.setBundleItemList(bundleItemList);

        int rows = bundleContentMapper.insertByBundle(b);

        Assert.assertEquals(true, (rows > 0));

        Bundle updated = bundleMapper.getById(b.getId());

        logger.info(updated.toString());

    }

    /*
    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        List<SystemPara> systemParaList = albumMapper.getLanguageAll();

        if(systemParaList != null && !systemParaList.isEmpty()){

            SystemPara dummy = systemParaList.get(0);

            dummy.setName("NEWNAME");
            dummy.setDescription("New description");
            dummy.setOwner("NEWOWNER");
            dummy.setValue("2345");
            dummy.setShow(false);

            int updated = albumMapper.update(dummy);

            Assert.assertEquals(true, (updated > 0));

            SystemPara dummyUpdated = albumMapper.getLanguageById(dummy.getId());

            Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
            Assert.assertEquals(true, dummy.getDescription().equals(dummyUpdated.getDescription()));
            Assert.assertEquals(true, dummy.getOwner().equals(dummyUpdated.getOwner()));
            Assert.assertEquals(true, dummy.getValue().equals(dummyUpdated.getValue()));
            Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());

        }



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
