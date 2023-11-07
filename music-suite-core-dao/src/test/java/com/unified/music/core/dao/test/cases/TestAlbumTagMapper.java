package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumTag;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.entities.tag.Tag;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.AlbumTagMapper;
import com.unified.music.core.dao.mapper.RecordLabelMapper;
import com.unified.music.core.dao.mapper.TagMapper;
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
public class TestAlbumTagMapper implements TestMapper<Album>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    @Autowired
    TagMapper tagMapper;

    @Autowired
    AlbumTagMapper albumTagMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Album prepareDummy() throws SQLException {

        Album a = new Album();
        a.setId(albumMapper.getNextId());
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

        int id = albumMapper.insert(a);

        Assert.assertEquals(true, (id > 0));

        return a;

    }

    @Override
    public void cleanupDummy(Album dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertAlbumTag() throws Exception {

        Album a = this.prepareDummy();

        List<AlbumTag> albumTagList = new ArrayList<AlbumTag>();

        AlbumTag albumTag = new AlbumTag();

        Tag t = new Tag();
        t.setName("genre 1");
        t.getPrompt().setPromptFile("/sample/path/genre1.wav");
        t.setDisplayPosition(null);
        t.setShow(true);
        tagMapper.insert(t);

        albumTag.setTag(t);

        albumTagList.add(albumTag);

        a.setAlbumTagList(albumTagList);

        int rows = albumTagMapper.insertByAlbum(a);

        Assert.assertEquals(true, (rows > 0));

        Album updated = albumMapper.getById(a.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteAlbumTag() throws Exception {

        Album a = this.prepareDummy();

        List<AlbumTag> albumTagList = new ArrayList<AlbumTag>();

        AlbumTag albumTag = new AlbumTag();

        Tag t = new Tag();
        t.setName("genre 1");
        t.getPrompt().setPromptFile("/sample/path/genre1.wav");
        t.setDisplayPosition(null);
        t.setShow(true);
        tagMapper.insert(t);

        albumTag.setTag(t);

        albumTagList.add(albumTag);

        a.setAlbumTagList(albumTagList);

        albumTagMapper.insertByAlbum(a);

        logger.info(a.toString());

        int rows = albumTagMapper.deleteByAlbumId(a.getId());

        Assert.assertEquals(true, (rows > 0));

        Album updated = albumMapper.getById(a.getId());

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
