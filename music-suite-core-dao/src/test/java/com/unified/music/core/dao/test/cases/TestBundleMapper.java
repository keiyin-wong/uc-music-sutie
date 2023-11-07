package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.price.Price;
import com.unified.music.core.dao.mapper.BundleMapper;
import com.unified.music.core.dao.mapper.ContentProviderMapper;
import com.unified.music.core.dao.mapper.PriceMapper;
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
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestBundleMapper implements TestMapper<Bundle>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    PriceMapper priceMapper;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    @Autowired
    BundleMapper bundleMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    private static int num = 1;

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
    @Ignore
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Bundle> bundleList = bundleMapper.getAll(2, null, null);

        bundleList.stream().forEach((Bundle b) -> {
            logger.info(b.toString());
            logger.info("==============================num: {}", num);
            num++;
        });

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testGetFiltered() throws Exception {

        this.prepareDummy();

        List<Bundle> bundleList = bundleMapper.getFiltered(null, null, null, null, 2, null, null);

        bundleList.stream().forEach((Bundle b) -> {
            logger.info(b.toString());
            logger.info("==============================num: {}", num);
            num++;
        });

    }

    @Test
    @Rollback(true)
    @Ignore
    public void testGetById() throws Exception {

        Bundle dummy = this.prepareDummy();

        Bundle selected = bundleMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountAll() throws Exception {
    	
    	this.prepareDummy();
    	
    	int count = bundleMapper.countAll(1);
    	
    	logger.info("Total count: {}", count);
    	
    }
    
    @Test
    @Rollback(true)
    @Ignore
    public void testCountFiltered() throws Exception {
    	
    	this.prepareDummy();
    	
    	int count = bundleMapper.countFiltered(null, null, null, null, 2);
    	
    	logger.info("Total count: {}", count);
    	
    }

    @Test
    @Rollback(true)
    @Ignore
    public void testUpdate() throws Exception {

        Bundle dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");
        dummy.setDeactivationDate(new Date());
        dummy.setCharged(true);
        dummy.setRenewable(true);
        dummy.setRedemptionPoint(1111);
        dummy.setDayLifecycle(10);
        dummy.setDisplayPosition(null);
        dummy.setShow(true);

        int updated = bundleMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Bundle dummyUpdated = bundleMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));
        //Assert.assertEquals(true, dummy.getApprovalStatus() == dummyUpdated.getApprovalStatus());
        //Assert.assertEquals(true, dummy.getDeactivationDate().equals(dummyUpdated.getDeactivationDate()));
        Assert.assertEquals(true, dummy.isCharged() == dummyUpdated.isCharged());
        Assert.assertEquals(true, dummy.isRenewable() == dummyUpdated.isRenewable());
        Assert.assertEquals(true, dummy.getRedemptionPoint().equals(dummyUpdated.getRedemptionPoint()));
        Assert.assertEquals(true, dummy.getDayLifecycle() == dummyUpdated.getDayLifecycle());
        Assert.assertEquals(true, dummy.getDisplayPosition() == dummyUpdated.getDisplayPosition());
        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());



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
