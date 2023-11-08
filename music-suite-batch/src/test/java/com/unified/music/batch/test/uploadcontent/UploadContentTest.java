package com.unified.music.batch.test.uploadcontent;

import static org.hamcrest.CoreMatchers.is;

import java.io.File;
import java.util.List;
import java.util.UUID;

import javax.annotation.PostConstruct;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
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
import com.unified.music.batch.util.ArtistHelper;
import com.unified.music.batch.util.TranslationHelper;
import com.unified.music.entities.Translation;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumArtist;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;

import lombok.Setter;

@RunWith(SpringRunner.class)
@ContextConfiguration(locations = {"classpath:applicationContext.xml"})
@Ignore
public class UploadContentTest {
	
	private final Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	private UploadContentProcessor uploadContentProcessor;
	
	@Autowired
	private DummyApiService apiService;
	
//	@Autowired
//	private SystemParaConfig systemParaConfig;
	
	@Rule
	public TestName name = new TestName();
	
	UploadContentRequest req;
	
	UploadContentResult result;
	
	UploadContentResult resultCloneForCleanUpContent;
	
	int counter = 0;
	
	// Upload content modular tests
//	@Test
//	public void preProcessTest() {
//		
//	}
//	
//	@Test
//	public void validateTest() {
//		
//	}
	
	@Before
	public void setUp() throws Exception {
		log.info("setUp counter: {}", counter);
		if(counter == 0) {
			uploadContentProcessor.process(InitBaseDummy.uploadBaseContent());
			req = InitBaseDummy.uploadBaseContent();
			counter++;
		}
		req = InitBaseDummy.uploadBaseContent();
	}
	
	@After
	public void tearDown() throws ApiException {
		log.info("tearDown");
		if(result.getNewId() != -1) {
			log.info("inside tearDown, newId={}", result.getNewId());
			apiService.contentServicesApi.deleteById(req.getReferenceId(), result.getNewId());	
		}
		req = null;
		result = null;
	}
	
	// Test cases
	// Success - Normal cases
	@Test
	public void uniqueContentName() throws Exception {
		log.info("uniqueContentName");
		req.setItemId(name.getMethodName());
		req.setContentName(UploadUniqueDummyData.CONTENT_NAME);
		req.setContentNameOthers(UploadUniqueDummyData.CONTENT_NAME_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_NAME, content.getName());
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), content.getTranslationList()));
	}
	
	@Test
	public void uniqueAlbumName() throws Exception {
		req.setItemId(name.getMethodName());
		req.setAlbumName(UploadUniqueDummyData.ALBUM_NAME);
		req.setAlbumNameOthers(UploadUniqueDummyData.ALBUM_NAME_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		for(Album album : content.getAlbumList()) {
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME, album.getName());
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
		}
	}

	
	@Test
	public void uniqueContentArtistName() throws Exception {	
		req.setItemId(name.getMethodName());
		req.setContentArtistName(UploadUniqueDummyData.CONTENT_ARTIST_NAME);
		req.setContentArtistNameOthers(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		resultCloneForCleanUpContent = result;
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME, 
				ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS, 
				ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
		
		duplicate_uniqueContentArtistName();
		result = resultCloneForCleanUpContent;
	}
	
	// Success - Boundary cases
	@Test
	public void existingContentName_existingArtistName_emptyAlbumName() throws Exception {
		req.setItemId(name.getMethodName());
		req.setAlbumName("");
		req.setAlbumNameOthers("");
		req.setAlbumMainArtistName("");
		req.setAlbumMainArtistNameOthers("");
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		resultCloneForCleanUpContent = result;
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertTrue(content.getAlbumList().isEmpty());
		
		duplicate_existingContentName_existingArtistName_emptyAlbumName();
		emptyAlbum_withAlbumArtist();
		result = resultCloneForCleanUpContent;
	}
	
	@Test
	public void twoUniqueContentArtist() throws Exception {
		req.setItemId(name.getMethodName());
		req.setContentArtistName(UploadUniqueDummyData.CONTENT_ARTIST_NAME_MULTIPLE);
		req.setContentArtistNameOthers(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS_MULTIPLE);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME_MULTIPLE, 
				ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS_MULTIPLE, 
				ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
	}
	
	@Test
	public void oneUniqueOneExistingContentArtist() throws Exception {
		req.setItemId(name.getMethodName());
		req.setContentArtistName(UploadUniqueDummyData.CONTENT_ARTIST_NAME + "|" + req.getContentArtistName());
		req.setContentArtistNameOthers(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS + "|" + req.getContentArtistNameOthers());
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(req.getContentArtistName(), ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(req.getContentArtistNameOthers(), ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
	}
	
	@Test
	public void oneUniqueOneExistingContentArtist_existingContentArtistAsAlbumArtist() throws Exception {
		String albumArtistSameWithContentArtistNameTest = req.getContentArtistName();
		String albumArtistOthersSameWithContentArtistNameOthersTest = req.getContentArtistNameOthers();
		String contentArtist = UploadUniqueDummyData.CONTENT_ARTIST_NAME + "|" + albumArtistSameWithContentArtistNameTest;
		String contentArtistOthers = UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS + "|" + albumArtistOthersSameWithContentArtistNameOthersTest;
		
		req.setItemId(name.getMethodName());
		req.setContentArtistName(contentArtist);
		req.setContentArtistNameOthers(contentArtistOthers);
		req.setAlbumName(UploadUniqueDummyData.ALBUM_NAME);
		req.setAlbumNameOthers(UploadUniqueDummyData.ALBUM_NAME_OTHERS);
		req.setAlbumMainArtistName(albumArtistSameWithContentArtistNameTest);
		req.setAlbumMainArtistNameOthers(albumArtistOthersSameWithContentArtistNameOthersTest);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(contentArtist, ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(contentArtistOthers, ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
		for(Album album : content.getAlbumList()) {
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME, album.getName());
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
			for(AlbumArtist albumArtist : album.getAlbumArtistList()) {
				Assert.assertEquals(albumArtistSameWithContentArtistNameTest, albumArtist.getArtist().getName());
				Assert.assertEquals(albumArtistOthersSameWithContentArtistNameOthersTest, TranslationHelper.reduceTranslationList(req.getLanguageId(),albumArtist.getArtist().getTranslationList()));
			}
		}
	}
	
	@Test
	public void oneUniqueOneExistingContentArtist_sameUniqueAlbumArtist() throws Exception {
		String contentArtist = req.getContentArtistName() + "|" + UploadUniqueDummyData.CONTENT_ARTIST_NAME;
		String contentArtistOthers = req.getContentArtistNameOthers() + "|" + UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS;
		
		req.setItemId(name.getMethodName());
		req.setContentArtistName(contentArtist);
		req.setContentArtistNameOthers(contentArtistOthers);
		req.setAlbumName(UploadUniqueDummyData.ALBUM_NAME);
		req.setAlbumNameOthers(UploadUniqueDummyData.ALBUM_NAME_OTHERS);
		req.setAlbumMainArtistName(UploadUniqueDummyData.CONTENT_ARTIST_NAME);
		req.setAlbumMainArtistNameOthers(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(contentArtist, ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(contentArtistOthers, ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
		for(Album album : content.getAlbumList()) {
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME, album.getName());
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
			for(AlbumArtist albumArtist : album.getAlbumArtistList()) {
				Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME, albumArtist.getArtist().getName());
				Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(),albumArtist.getArtist().getTranslationList()));
			}
		}
	}
	
	@Test
	public void oneUniqueOneExistingContentArtist_uniqueAlbumArtist() throws Exception {
		String contentArtist = req.getContentArtistName() + "|" + UploadUniqueDummyData.CONTENT_ARTIST_NAME;
		String contentArtistOthers = req.getContentArtistNameOthers() + "|" + UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS;
		
		req.setItemId(name.getMethodName());
		req.setContentArtistName(contentArtist);
		req.setContentArtistNameOthers(contentArtistOthers);
		req.setAlbumName(UploadUniqueDummyData.ALBUM_NAME);
		req.setAlbumNameOthers(UploadUniqueDummyData.ALBUM_NAME_OTHERS);
		req.setAlbumMainArtistName(UploadUniqueDummyData.ALBUM_MAIN_ARTIST);
		req.setAlbumMainArtistNameOthers(UploadUniqueDummyData.ALBUM_MAIN_ARTIST_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(contentArtist, ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(contentArtistOthers, ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
		for(Album album : content.getAlbumList()) {
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME, album.getName());
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
			for(AlbumArtist albumArtist : album.getAlbumArtistList()) {
				Assert.assertEquals(UploadUniqueDummyData.ALBUM_MAIN_ARTIST, albumArtist.getArtist().getName());
				Assert.assertEquals(UploadUniqueDummyData.ALBUM_MAIN_ARTIST_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(),albumArtist.getArtist().getTranslationList()));
			}
		}
	}
	
	// Not so correct, but acceptable
	@Test
	public void twoUniqueContentArtist_oneTranslation() throws Exception {
		req.setItemId(name.getMethodName());
		req.setContentArtistName(UploadUniqueDummyData.CONTENT_ARTIST_NAME_MULTIPLE);
		req.setContentArtistNameOthers(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS);
		req.setAlbumName(UploadUniqueDummyData.ALBUM_NAME);
		req.setAlbumNameOthers(UploadUniqueDummyData.ALBUM_NAME_OTHERS);
		req.setAlbumMainArtistName(UploadUniqueDummyData.ALBUM_MAIN_ARTIST);
		req.setAlbumMainArtistNameOthers(UploadUniqueDummyData.ALBUM_MAIN_ARTIST_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		// Expect insert one content artist only
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME, ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS, ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
		for(Album album : content.getAlbumList()) {
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME, album.getName());
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
			for(AlbumArtist albumArtist : album.getAlbumArtistList()) {
				log.info("albumArtist: {}", albumArtist);
				Assert.assertEquals(UploadUniqueDummyData.ALBUM_MAIN_ARTIST, albumArtist.getArtist().getName());
				Assert.assertEquals(UploadUniqueDummyData.ALBUM_MAIN_ARTIST_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(),albumArtist.getArtist().getTranslationList()));
			}
		}
	}

	@Test
	public void oneUniqueContentArtist_twoTranslation() throws Exception {
		req.setItemId(name.getMethodName());
		req.setContentArtistName(UploadUniqueDummyData.CONTENT_ARTIST_NAME);
		req.setContentArtistNameOthers(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS_MULTIPLE);
		req.setAlbumName(UploadUniqueDummyData.ALBUM_NAME);
		req.setAlbumNameOthers(UploadUniqueDummyData.ALBUM_NAME_OTHERS);
		req.setAlbumMainArtistName(UploadUniqueDummyData.ALBUM_MAIN_ARTIST);
		req.setAlbumMainArtistNameOthers(UploadUniqueDummyData.ALBUM_MAIN_ARTIST_OTHERS);
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.GENERIC_SUCCESS.getCode(), result.getResultCode());
		
		// Expect insert one content artist only
		Content content = apiService.contentMapper.getById(result.getNewId());
		Assert.assertEquals(name.getMethodName() + "|", content.getComment());
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME, ArtistHelper.getContentArtistPipeSeparated(content.getArtistList()));
		Assert.assertEquals(UploadUniqueDummyData.CONTENT_ARTIST_NAME_OTHERS, ArtistHelper.getContentArtistOthersPipeSeparated(req.getLanguageId(), content.getArtistList()));
		for(Album album : content.getAlbumList()) {
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME, album.getName());
			Assert.assertEquals(UploadUniqueDummyData.ALBUM_NAME_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(), album.getTranslationList()));
			for(AlbumArtist albumArtist : album.getAlbumArtistList()) {
				log.info("albumArtist: {}", albumArtist);
				Assert.assertEquals(UploadUniqueDummyData.ALBUM_MAIN_ARTIST, albumArtist.getArtist().getName());
				Assert.assertEquals(UploadUniqueDummyData.ALBUM_MAIN_ARTIST_OTHERS, TranslationHelper.reduceTranslationList(req.getLanguageId(),albumArtist.getArtist().getTranslationList()));
			}
		}
	}
	
	
	
	// Fail test cases. Must be triggered after success case, thus mostly are private
	@Test
	public void duplicate_initialContent() throws Exception {
		req.setItemId("duplicate_initialContent");
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.ALREADY_EXISTED_IN_DB.getCode(), result.getResultCode());
	}

	private void duplicate_existingContentName_existingArtistName_emptyAlbumName() throws Exception {
		req.setItemId("duplicate_existingContentName_existingArtistName_emptyAlbumName");
		req.setAlbumName("");
		req.setAlbumNameOthers("");
		req.setAlbumMainArtistName("");
		req.setAlbumMainArtistNameOthers("");
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.ALREADY_EXISTED_IN_DB.getCode(), result.getResultCode());
	}
	
	private void duplicate_uniqueContentArtistName() throws Exception {
		req.setItemId("duplicate_uniqueContentArtistName");
		req.setAlbumMainArtistName("Artist without album");
		req.setAlbumMainArtistNameOthers("Artist without album translation");
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.ALREADY_EXISTED_IN_DB.getCode(), result.getResultCode());
	}
	
	private void emptyAlbum_withAlbumArtist() throws Exception {
		req.setItemId("emptyAlbum_withAlbumArtist");
		req.setAlbumName("");
		req.setAlbumNameOthers("");
		req.setAlbumMainArtistName("Artist without album");
		req.setAlbumMainArtistNameOthers("Artist without album translation");
		result = uploadContentProcessor.process(req);
		Assert.assertEquals(ResponseCodes.ALREADY_EXISTED_IN_DB.getCode(), result.getResultCode());
	}

	
}
