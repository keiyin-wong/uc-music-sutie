package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.tag.Tag;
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
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext-test.xml"})
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value="musicCoreTransactionManager")
@Ignore
public class TestTagMapper implements TestMapper<Tag>{

    @Rule
    @Autowired
    public LogTestRule logTestRule;

    @Autowired
    TagMapper tagMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Tag prepareDummy() throws SQLException {

        Tag t = new Tag();
        t.setId(tagMapper.getNextId());
        t.setName("genre 1");
        t.getPrompt().setPromptFile("/sample/path/genre1.wav");
        t.setDisplayPosition(null);
        t.setShow(true);

        Assert.assertNotEquals(null, tagMapper);

        int id = tagMapper.insert(t);

        Assert.assertEquals(true, (id > 0));

        return t;

    }

    @Override
    public void cleanupDummy(Tag dummy) throws SQLException {

    }

    @Test
    @Rollback(true)
    public void testGetAll() throws Exception {

        this.prepareDummy();

        List<Tag> genreList = tagMapper.getAll(null, null);

        genreList.stream().forEach((Tag t) -> {
            logger.info(t.toString());
        });

    }

    @Test
    @Rollback(true)
    public void testGetById() throws Exception {

        Tag dummy = this.prepareDummy();

        Tag selected = tagMapper.getById(dummy.getId());

        Assert.assertEquals(dummy.getId(), selected.getId());

    }

    @Test
    @Rollback(true)
    public void testGetByName() throws Exception {

        Tag dummy = this.prepareDummy();

        Tag selected = tagMapper.getByName(dummy.getName());

        Assert.assertEquals(true, dummy.getName().equals(selected.getName()));

    }

    @Test
    @Rollback(true)
    public void testUpdate() throws Exception {

        Tag dummy = this.prepareDummy();

        dummy.setName("NEWNAME");
        dummy.getPrompt().setPromptFile("/sample/path/newname.wav");
        dummy.setDisplayPosition(1);
        dummy.setShow(false);

        int updated = tagMapper.update(dummy);

        Assert.assertEquals(true, (updated > 0));

        Tag dummyUpdated = tagMapper.getById(dummy.getId());

        Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
        Assert.assertEquals(true, dummy.getPromptFile().equals(dummyUpdated.getPromptFile()));
        Assert.assertEquals(true, dummy.getDisplayPosition() == dummyUpdated.getDisplayPosition());
        Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());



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
