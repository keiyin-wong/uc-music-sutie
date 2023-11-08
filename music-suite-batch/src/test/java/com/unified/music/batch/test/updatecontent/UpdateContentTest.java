package com.unified.music.batch.test.updatecontent;

import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestName;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import com.unified.api_client.invoker.ApiException;
import com.unified.music.batch.config.SystemParaConfig;
import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.services.DummyApiService;
import com.unified.music.batch.task.uploadcontent.UploadContentProcessor;
import com.unified.music.batch.task.uploadcontent.UploadContentRequest;
import com.unified.music.batch.task.uploadcontent.UploadContentResult;
import com.unified.music.batch.test.dummy.InitBaseDummy;
import com.unified.music.batch.util.TranslationHelper;
import com.unified.music.batch.utils.CustomStringUtils;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumArtist;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;

import org.junit.Assert;

@RunWith(SpringRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext.xml"})
@Ignore
public class UpdateContentTest {
	
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private UploadContentProcessor uploadContentProcessor;
	
	@Autowired
	private DummyApiService apiService;
	
	@Autowired
	private SystemParaConfig systemParaConfig;
	
	@Rule
	public TestName name = new TestName();
	
	private static long musicSuiteId;
	
	UploadContentRequest req;
	
	UploadContentResult result;
	
	UploadContentResult resultCloneForCleanUp;
	
	static int counter = 0;
	
	@Before
	public void setUp() throws Exception {
		log.info("setUp");
		if(counter == 0) {
			musicSuiteId = uploadContentProcessor.process(InitBaseDummy.uploadBaseContent()).getNewId();
			Assert.assertNotEquals(musicSuiteId, -1L);
			counter++;
		}
		req = UpdateDummyAttributes.initBaseContent(musicSuiteId);
	}
	
	@After
	public void tearDown() throws ApiException {
		log.info("tearDown");

	}
	
	@Test
	public void updateValues() throws Exception {
		req.setItemId(UpdateDummyAttributes.ITEM_ID);
		req.setContentName(UpdateDummyAttributes.CONTENT_NAME);
		req.setContentNameOthers(UpdateDummyAttributes.CONTENT_NAME_OTHERS);
		req.setContentArtistNameOthers(UpdateDummyAttributes.CONTENT_ARTIST_NAME_OTHERS);
		req.setIsrcCode(UpdateDummyAttributes.ISRC_CODE);
		req.setAlbumNameOthers(UpdateDummyAttributes.ALBUM_NAME_OTHERS);
		req.setUpcCode(UpdateDummyAttributes.UPC_CODE);
		req.setAlbumMainArtistNameOthers(UpdateDummyAttributes.ALBUM_MAIN_ARTIST_OTHERS);
		req.setReleaseDate(UpdateDummyAttributes.RELEASE_DATE);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(UpdateDummyAttributes.ITEM_ID + "|", content.getComment());
		Assert.assertEquals(UpdateDummyAttributes.CONTENT_NAME, content.getName());
		Assert.assertEquals(UpdateDummyAttributes.CONTENT_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), content.getTranslationList()));
		Assert.assertEquals(UpdateDummyAttributes.ISRC_CODE, content.getIsrcCode());
		for(Artist artist : content.getArtistList()) {
			Assert.assertEquals(UpdateDummyAttributes.CONTENT_ARTIST_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), artist.getTranslationList()));	
		}
		for (Album album : content.getAlbumList()) {
			Assert.assertEquals(UpdateDummyAttributes.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
			Assert.assertEquals(UpdateDummyAttributes.UPC_CODE, album.getUpcCode());
			for(AlbumArtist albumArtist : album.getAlbumArtistList()) {
				Assert.assertEquals(UpdateDummyAttributes.ALBUM_MAIN_ARTIST_OTHERS, albumArtist.getArtist().getName());	
			}
			Assert.assertEquals(Integer.parseInt(UpdateDummyAttributes.YEAR_RELEASED), album.getYearReleased().intValue());
		}
	}
	
//	@Test
//	public void updateEntities() {
//		
//	}
//	
//	@Test
//	public void updateFiles() {
//		
//	}
	
}
