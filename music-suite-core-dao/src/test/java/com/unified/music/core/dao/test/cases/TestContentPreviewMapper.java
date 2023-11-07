package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentPreview;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.recordlabel.RecordLabel;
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
public class TestContentPreviewMapper implements TestMapper<Content>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ContentProviderMapper contentProviderMapper;

    @Autowired
    ContentMapper contentMapper;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    @Autowired
    ContentPreviewMapper contentPreviewMapper;

    @Autowired
    ChannelMapper channelMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Content prepareDummy() throws SQLException {

        Content c = new Content();
        c.setName("content 1");
        c.getPrompt().setPromptFile("/sample/path/content1.wav");
        c.setDeactivationDate(null);
        c.setDisplayPosition(null);
        c.setShow(true);
        c.setIsrcCode(null);

        ContentProvider cp = new ContentProvider();
        cp.setName("content provider 1");
        cp.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");

        Assert.assertNotEquals(null, contentProviderMapper);
        contentProviderMapper.insert(cp);

        c.setContentProvider(cp);

        Album a = new Album();
        a.setName("album 1");
        a.getPrompt().setPromptFile("/sample/path/album1.wav");
        a.setYearReleased(1976);
        a.setDisplayPosition(1);
        a.setShow(false);

        RecordLabel rl = new RecordLabel();
        rl.setName("record label 1");
        rl.getPrompt().setPromptFile("/sample/path/recordLabel1.wav");

        Assert.assertNotEquals(null, recordLabelMapper);
        recordLabelMapper.insert(rl);

        a.setRecordLabel(rl);

        Assert.assertNotEquals(null, albumMapper);
        albumMapper.insert(a);

        c.setAlbumList(Arrays.asList(a));

        int id = contentMapper.insert(c);

        Assert.assertEquals(true, (id > 0));

        return c;

    }

    @Override
    public void cleanupDummy(Content dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertContentPreview() throws Exception {

        Content c = this.prepareDummy();

        List<ContentPreview> contentPreviewList = new ArrayList<ContentPreview>();

        ContentPreview contentPreview = new ContentPreview();
        contentPreview.setFile("/sample/file/contentPreview1.wav");

        Channel channel = new Channel();
        channel.setName("channel 1");
        channel.setCode("CHANNEL1");
        channelMapper.insert(channel);

        contentPreview.setChannel(channel);
        contentPreviewList.add(contentPreview);

        c.setContentPreviewList(contentPreviewList);

        int rows = contentPreviewMapper.insertByContent(c);

        Assert.assertEquals(true, (rows > 0));

        Content updated = contentMapper.getById(c.getId());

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
