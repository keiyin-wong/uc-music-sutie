package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Chart;
import com.unified.music.entities.ChartItem;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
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
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestAlbumChartItemMapper implements TestMapper<Chart<Album>>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    AlbumChartMapper albumChartMapper;

    @Autowired
    AlbumMapper albumMapper;

    @Autowired
    AlbumChartItemMapper albumChartItemMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Chart<Album> prepareDummy() throws SQLException {

        Chart<Album> cc = new Chart<>();
        cc.setId(albumChartMapper.getNextId());
        cc.setName("genre 1");
        cc.getPrompt().setPromptFile("/sample/path/genre1.wav");

        Assert.assertNotEquals(null, albumChartMapper);

        int id = albumChartMapper.insert(cc);

        Assert.assertEquals(true, (id > 0));

        return cc;

    }

    @Override
    public void cleanupDummy(Chart<Album> dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testInsertAlbumChartItem() throws Exception {

        Chart<Album> b = this.prepareDummy();

        List<ChartItem<Album>> chartItemList = new ArrayList<>();

        ChartItem<Album> chartItem = new ChartItem<>();
        chartItem.setRankNumber(1);
        chartItem.setRelatedDate(new Date());
        chartItem.setRelatedTotal(10000);

        Album album = new Album();
        album.setName("album 1");
        album.getPrompt().setPromptFile("/sample/path/album1.wav");
        album.setYearReleased(1976);
        album.setDisplayPosition(1);
        album.setShow(false);

        Assert.assertNotEquals(null, albumMapper);
        albumMapper.insert(album);

        chartItem.setChartItem(album);

        chartItemList.add(chartItem);

        b.setChartItemList(chartItemList);

        int rows = albumChartItemMapper.insertByAlbumChart(b);

        Assert.assertEquals(true, (rows > 0));

        Chart<Album> updated = albumChartMapper.getById(b.getId());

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
