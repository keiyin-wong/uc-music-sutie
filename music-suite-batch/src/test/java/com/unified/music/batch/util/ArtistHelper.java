package com.unified.music.batch.util;

import java.util.List;

import org.junit.Assert;

import com.unified.music.batch.test.uploadcontent.UploadUniqueDummyData;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.album.AlbumArtist;
import com.unified.music.entities.artist.Artist;

public class ArtistHelper {

	public static String getContentArtistPipeSeparated(List<Artist> artistList) {
		String artistNames = "";
		for(Artist artist : artistList) {
			if(artistNames.isEmpty()) {
				artistNames = artist.getName();
			}
			else {
				artistNames = artistNames + "|" + artist.getName();
			}
		}
		return artistNames;
	}

	public static String getContentArtistOthersPipeSeparated(long languageId, List<Artist> artistList) {
		String artistNameOthers = "";
		for(Artist artist : artistList) {
			if(artistNameOthers.isEmpty()) {
				artistNameOthers = TranslationHelper.reduceTranslationList(languageId, artist.getTranslationList());
			}
			else {
				artistNameOthers = artistNameOthers + "|" + TranslationHelper.reduceTranslationList(languageId, artist.getTranslationList());
			}
		}
		return artistNameOthers;
	}
}
