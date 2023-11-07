package com.unified.music.core.dao.test.cases;

import com.unified.music.entities.Chart;
import com.unified.music.entities.ChartItem;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleItem;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.contentprovider.ContentProvider;
import com.unified.music.entities.price.Price;
import com.unified.music.entities.service.Service;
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
import java.util.Date;
import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath:applicationContext-test.xml" })
//if have more than one db connection and transaction manager, define value in @Transactional
@Transactional(value = "musicCoreTransactionManager")
@Ignore
public class TestContentChartItemMapper implements TestMapper<Chart<Content>> {

	@Rule
	@Autowired
	public LogTestRule logTestRule;

	@Autowired
	ContentChartMapper contentChartMapper;

	@Autowired
	ContentProviderMapper contentProviderMapper;

	@Autowired
	AlbumMapper albumMapper;

	@Autowired
	ContentMapper contentMapper;

	@Autowired
	ContentChartItemMapper contentChartItemMapper;

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public Chart<Content> prepareDummy() throws SQLException {

		Chart<Content> cc = new Chart<>();
		cc.setId(contentChartMapper.getNextId());
		cc.setName("genre 1");
		cc.getPrompt().setPromptFile("/sample/path/genre1.wav");

		Assert.assertNotEquals(null, contentChartMapper);

		int id = contentChartMapper.insert(cc);

		Assert.assertEquals(true, (id > 0));

		return cc;

	}

	@Override
	public void cleanupDummy(Chart<Content> dummy) throws SQLException {

	}

	@Test
	@Rollback(true)
	public void testInsertContentChartItem() throws Exception {

		Chart<Content> b = this.prepareDummy();

		List<ChartItem<Content>> chartItemList = new ArrayList<>();

		ChartItem<Content> chartItem = new ChartItem<>();
		chartItem.setRankNumber(1);
		chartItem.setRelatedDate(new Date());
		chartItem.setRelatedTotal(10000);

		Content content = new Content();
		content.setName("content 1");
		content.getPrompt().setPromptFile("/sample/path/content1.wav");
		content.setDeactivationDate(null);
		content.setDisplayPosition(1);
		content.setShow(true);
		content.setIsrcCode(null);

		ContentProvider contentProvider = new ContentProvider();
		contentProvider.setName("content provider 1");
		contentProvider.getPrompt().setPromptFile("/sample/path/contentProvider1.wav");

		Assert.assertNotEquals(null, contentProviderMapper);
		contentProviderMapper.insert(contentProvider);

		content.setContentProvider(contentProvider);

		Album album = new Album();
		album.setName("album 1");
		album.getPrompt().setPromptFile("/sample/path/album1.wav");
		album.setYearReleased(1976);
		album.setDisplayPosition(1);
		album.setShow(false);

		Assert.assertNotEquals(null, albumMapper);
		albumMapper.insert(album);

		content.setAlbumList(Arrays.asList(album));

		Assert.assertNotEquals(null, contentMapper);
		contentMapper.insert(content);

		chartItem.setChartItem(content);

		chartItemList.add(chartItem);

		b.setChartItemList(chartItemList);

		int rows = contentChartItemMapper.insertByContentChart(b);

		Assert.assertEquals(true, (rows > 0));

		Chart<Content> updated = contentChartMapper.getById(b.getId());

		logger.info(updated.toString());

	}

	/*
	 * @Test
	 * 
	 * @Rollback(true) public void testUpdate() throws Exception {
	 * 
	 * List<SystemPara> systemParaList = albumMapper.getLanguageAll();
	 * 
	 * if(systemParaList != null && !systemParaList.isEmpty()){
	 * 
	 * SystemPara dummy = systemParaList.get(0);
	 * 
	 * dummy.setName("NEWNAME"); dummy.setDescription("New description");
	 * dummy.setOwner("NEWOWNER"); dummy.setValue("2345"); dummy.setShow(false);
	 * 
	 * int updated = albumMapper.update(dummy);
	 * 
	 * Assert.assertEquals(true, (updated > 0));
	 * 
	 * SystemPara dummyUpdated = albumMapper.getLanguageById(dummy.getId());
	 * 
	 * Assert.assertEquals(true, dummy.getName().equals(dummyUpdated.getName()));
	 * Assert.assertEquals(true,
	 * dummy.getDescription().equals(dummyUpdated.getDescription()));
	 * Assert.assertEquals(true, dummy.getOwner().equals(dummyUpdated.getOwner()));
	 * Assert.assertEquals(true, dummy.getValue().equals(dummyUpdated.getValue()));
	 * Assert.assertEquals(true, dummy.isShow() == dummyUpdated.isShow());
	 * 
	 * }
	 * 
	 * 
	 * 
	 * }
	 * 
	 * /*
	 * 
	 * @Test
	 * 
	 * @Rollback(true) public void testDelete() throws Exception {
	 * 
	 * SystemPara dummy = this.prepareDummy();
	 * 
	 * int deleted = albumMapper.delete(dummy);
	 * 
	 * Assert.assertEquals(true, (deleted > 0));
	 * 
	 * SystemPara dummyDeleted = albumMapper.getLanguageById(dummy.getId());
	 * 
	 * Assert.assertEquals(true, dummyDeleted == null);
	 * 
	 * }
	 */

}
