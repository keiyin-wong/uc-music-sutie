package com.unified.music.profile.dao.test.cases;

import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.profile.dao.mapper.KeymapMapper;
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
public class TestKeymapMapper implements TestMapper<Keymap>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    KeymapMapper keymapMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Keymap prepareDummy() throws SQLException {

        Keymap k = new Keymap();
        k.setProfileMsisdn(11111);
        k.setName("playlist 1");
        k.setEnabled(false);
        k.setServiceId(1);

        int id = keymapMapper.insert(k);

        Assert.assertEquals(true, (id > 0));

        return k;

    }

    @Override
    public void cleanupDummy(Keymap dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdn() throws Exception {

        Keymap dummy = this.prepareDummy();

        List<Keymap> selected = keymapMapper.getByProfileMsisdn(dummy.getProfileMsisdn());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Keymap k) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), k.getProfileMsisdn());
            logger.info(k.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetByProfileMsisdnAndServiceId() throws Exception {

        Keymap dummy = this.prepareDummy();

        List<Keymap> selected = keymapMapper.getByProfileMsisdnAndServiceId(dummy.getProfileMsisdn(), dummy.getServiceId());

        Assert.assertEquals(true, selected != null && !selected.isEmpty());

        selected.stream().forEach((Keymap k) -> {
            Assert.assertEquals(dummy.getProfileMsisdn(), k.getProfileMsisdn());
            Assert.assertEquals(dummy.getServiceId(), k.getServiceId());
            logger.info(k.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Keymap dummy = this.prepareDummy();

        Keymap selected = keymapMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Keymap dummy = this.prepareDummy();

        Keymap selected = keymapMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        dummy.setEnabled(false);

        int updated = keymapMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Keymap dummyUpdated = keymapMapper.getByProfileMsisdnAndId(dummy.getProfileMsisdn(), dummy.getId());

        Assert.assertEquals(dummy.isEnabled(), dummyUpdated.isEnabled());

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
