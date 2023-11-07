package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.channel.Channel;
import com.unified.music.core.dao.mapper.ChannelMapper;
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
public class TestChannelMapper implements TestMapper<Channel>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ChannelMapper channelMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Channel prepareDummy() throws SQLException {

        Channel c = new Channel();
        c.setName("channel 1");
        c.setCode("CHANNEL1");
        c.setDescription("this is a description");

        Channel parent = new Channel();
        parent.setName("channel 2");
        parent.setCode("CHANNEL2");

        Assert.assertNotEquals(null, channelMapper);
        channelMapper.insert(parent);

        c.setParentChannel(parent);
        c.setEnabled(true);
        c.setShow(true);

        Assert.assertNotEquals(null, channelMapper);

        int id = channelMapper.insert(c);

        Assert.assertEquals(true, (id > 0));

        return c;

    }

    @Override
    public void cleanupDummy(Channel dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Channel> channelList = channelMapper.getAll(null, null);

        channelList.stream().forEach((Channel c) -> {
            logger.info(c.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Channel dummy = this.prepareDummy();

        Channel selected = channelMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testGetByCode() throws Exception {

        Channel dummy = this.prepareDummy();

        Channel selected = channelMapper.getByCode(dummy.getCode());

        Assert.assertEquals(dummy.getCode(), selected.getCode());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Channel dummy = this.prepareDummy();

        dummy.setName("CHANNEL 2");
        dummy.setDescription("This is channel 2");
        dummy.setParentChannel(null);
        dummy.setEnabled(false);
        dummy.setShow(false);

        int updated = channelMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Channel dummyUpdated = channelMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getDescription().equals(dummyUpdated.getDescription()));

        if(dummy.getParentChannel() == null){
            Assert.assertEquals(true, dummy.getParentChannel() == dummyUpdated.getParentChannel());
        }
        else {
            Assert.assertEquals(true, dummy.getParentChannel().getId() == dummyUpdated.getParentChannel().getId());
        }

        Assert.assertEquals(true, dummy.isEnabled() == dummyUpdated.isEnabled());

        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());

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
