package com.unified.music.api.utils.extractor;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.unified.music.entities.album.Album;

public class AlbumBatchExtractor {
	
	public static List<Album> extractFromIds(String albumIds){
		if(albumIds == null || albumIds.isEmpty()) {
			return null;
		}
		else {
			return Arrays.stream(albumIds.split(",")).map(s -> s.trim()).distinct().map((String albumIdString) -> {
				Album album = new Album();
				album.setId(Long.parseLong(albumIdString));
				return album;
			}).collect(Collectors.toList());
		}
	}
}
