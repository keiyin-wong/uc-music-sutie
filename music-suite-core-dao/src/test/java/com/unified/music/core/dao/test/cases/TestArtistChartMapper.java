package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Chart;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.core.dao.mapper.AlbumChartMapper;
import com.unified.music.core.dao.mapper.ArtistChartMapper;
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
public class TestArtistChartMapper implements TestMapper<Chart<Artist>>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    ArtistChartMapper artistChartMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Chart<Artist> prepareDummy() throws SQLException {

        Chart<Artist> cc = new Chart<>();
        cc.setId(artistChartMapper.getNextId());
        cc.setName("genre 1");
        cc.getPrompt().setPromptFile("/sample/path/genre1.wav");

        Assert.assertNotEquals(null, artistChartMapper);

        int id = artistChartMapper.insert(cc);

        Assert.assertEquals(true, (id > 0));

        return cc;

    }

    @Override
    public void cleanupDummy(Chart<Artist> dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Chart<Artist>> artistChartList = artistChartMapper.getAll(null, null);

        artistChartList.stream().forEach((Chart<Artist> cc) -> {
            logger.info(cc.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Chart<Artist> dummy = this.prepareDummy();

        Chart<Artist> selected = artistChartMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Chart<Artist> dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");

        int updated = artistChartMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Chart<Artist> dummyUpdated = artistChartMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));



    }

    /*
    @Test
    @Rollback(true)
    public void testDelete() throws Exception {

        SystemPara dummy = this.prepareDummy();

        int deleted = tagMapper.delete(dummy);

        Assert.assertEquals(true, (deleted > 0));

        SystemPara dummyDeleted = tagMapper.getLanguageById(dummy.getId());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
