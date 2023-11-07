package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.price.Price;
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
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestPriceMapper implements TestMapper<Price>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    PriceMapper priceMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Price prepareDummy() throws SQLException {

        Price p = new Price();
        p.setName("price 1");
        p.setDescription("this is a description");
        p.setValue(100);
        p.setExternalId("PRICEEXT1");
        p.setEnabled(true);

        Assert.assertNotEquals(null, priceMapper);

        int id = priceMapper.insert(p);

        Assert.assertEquals(true, (id > 0));

        return p;

    }

    @Override
    public void cleanupDummy(Price dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Price> priceList = priceMapper.getAll(null, null);

        priceList.stream().forEach((Price p) -> {
            logger.info(p.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Price dummy = this.prepareDummy();

        Price selected = priceMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Price dummy = this.prepareDummy();

        logger.info("Original: "+dummy.toString());

        dummy.setName("Price 2");
        dummy.setDescription("This is price 2");
        dummy.setValue(200);
        dummy.setExternalId("PRICEEXT2");
        dummy.setEnabled(false);

        int updated = priceMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Price dummyUpdated = priceMapper.getById(dummy.getId());

        logger.info("Updated: "+dummyUpdated.toString());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getDescription().equals(dummyUpdated.getDescription()));
        Assert.assertEquals(true, dummy.getValue() == dummyUpdated.getValue());
        Assert.assertEquals(true, dummy.getExternalId().equals(dummyUpdated.getExternalId()));

        //Assert.assertEquals(true, dummy.isEnabled() == dummyUpdated.isEnabled());

    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = channelMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = channelMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
