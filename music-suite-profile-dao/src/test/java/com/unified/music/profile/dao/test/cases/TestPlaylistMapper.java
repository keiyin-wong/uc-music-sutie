package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.playlist.Playlist;
import com.unified.music.profile.dao.mapper.PlaylistMapper;
import com.unified.music.profile.dao.test.rules.LogTestRule;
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
@Transactional(value="musicProfileTransactionManager")
@Ignore
public class TestPlaylistMapper implements TestMapper<Playlist>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    PlaylistMapper playlistMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Playlist prepareDummy() throws SQLException {

        Playlist p = new Playlist();
        p.setProfileMsisdn(11111);
        p.setName("playlist 1");
        p.setEnabled(false);
        p.setServiceId(1);
        p.setCurrentPosition(0);
        p.setShuffle(false);

        int id = playlistMapper.insert(p);

        Assert.assertEquals(true, (id > 0));

        return p;

    }

    @Override
    public void cleanupDummy(Playlist dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdn() throws Exception {

        Playlist dummy = this.prepareDummy();

        List<Playlist> selected = playlistMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Playlist p) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), p.getProfileMsisdn());
            logger.info(p.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnAndServiceId() throws Exception {

        Playlist dummy = this.prepareDummy();

        List<Playlist> selected = playlistMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Playlist p) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), p.getProfileMsisdn());
            Assert.assertEquals(dummy.getServiceId(), p.getServiceId());
            logger.info(p.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Playlist dummy = this.prepareDummy();

        Playlist selected = playlistMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Playlist dummy = this.prepareDummy();

        Playlist selected = playlistMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        dummy.setEnabled(false);
        dummy.setCurrentPosition(1);
        dummy.setShuffle(true);

        int updated = playlistMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Playlist dummyUpdated = playlistMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.isEnabled(), dummyUpdated.isEnabled());
        Assert.assertEquals(dummy.getCurrentPosition(), dummyUpdated.getCurrentPosition());
        Assert.assertEquals(dummy.isShuffle(), dummyUpdated.isShuffle());

    }


    /*
    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Profile dummy = this.prepareDummy();

        Language language = new Language();
        language.setId(2);

        dummy.setLanguage(language);

        int updated = profileMapper.updateProfile(dummy);

        Assert.assertEquals(true, (updated > 0));

        Profile dummyUpdated = profileMapper.getProfileByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, dummy.getMsisdn() == dummyUpdated.getMsisdn());
        Assert.assertEquals(true, dummy.getPassword().equals(dummyUpdated.getPassword()));

        if(dummy.getLanguage() == null){
            Assert.assertEquals(true, dummy.getLanguage() == dummyUpdated.getLanguage());
        }
        else {
            Assert.assertEquals(true, dummy.getLanguage().getId() == dummyUpdated.getLanguage().getId());
        }



        logger.info(dummyUpdated.toString());

    }

    @Test
    //@Rollback(true)
    public void testDelete() throws Exception {

        Profile dummy = this.prepareDummy();

        int archived = profileMapper.archiveProfile(dummy);

        Assert.assertEquals(true, (archived == 1));

        int deleted = profileMapper.deleteProfile(dummy);

        Assert.assertEquals(true, (deleted == 1));

        Profile dummyDeleted = profileMapper.getProfileByMsisdn(dummy.getMsisdn());

        Assert.assertEquals(true, dummyDeleted == null);

    }
    */


}
