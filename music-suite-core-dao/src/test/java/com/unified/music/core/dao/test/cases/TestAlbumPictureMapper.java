package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Picture;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.recordlabel.RecordLabel;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.core.dao.mapper.AlbumPictureMapper;
import com.unified.music.core.dao.mapper.RecordLabelMapper;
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
public class TestAlbumPictureMapper implements TestMapper<Album>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    RecordLabelMapper recordLabelMapper;

    @Autowired
    AlbumPictureMapper albumPictureMapper;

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
    public void testInsertAlbumPicture() throws Exception {

        Album a = this.prepareDummy();

        List<Picture> pictureList = new ArrayList<Picture>();

        Picture picture = new Picture();
        picture.setPictureFile("/picture.jpg");
        picture.setPictureFileWidth(100);
        picture.setPictureFileHeight(100);

        pictureList.add(picture);

        a.setPictureList(pictureList);

        int rows = albumPictureMapper.insertByAlbum(a);

        Assert.assertEquals(true, (rows > 0));

        Album updated = albumMapper.getById(a.getId());

        logger.info(updated.toString());

    }

    @Test
    @Rollback(true)
    public void testDeleteAlbumPicture() throws Exception {

        Album a = this.prepareDummy();

        List<Picture> pictureList = new ArrayList<Picture>();

        Picture picture = new Picture();
        picture.setPictureFile("/picture.jpg");
        picture.setPictureFileWidth(100);
        picture.setPictureFileHeight(100);

        pictureList.add(picture);

        a.setPictureList(pictureList);

        albumPictureMapper.insertByAlbum(a);

        logger.info(a.toString());

        int rows = albumPictureMapper.deleteByAlbumId(a.getId());

        Assert.assertEquals(true, (rows > 0));

        Album updated = albumMapper.getById(a.getId());

        logger.info(updated.toString());

    }


}
