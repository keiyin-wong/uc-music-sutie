package com.unified.music.api.validator;

import java.util.Arrays;
import java.util.List;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.unified.music.core.dao.mapper.AlbumMapper;
import com.unified.music.entities.album.Album;

@Component
public class AlbumBatchValidator {
	@Autowired
	AlbumMapper albumMapper;
	
	public void validateIds(String albumIds) {
		List<String> albumIdStringList = Arrays.asList(albumIds.split(","));
		albumIdStringList.stream().forEach((String strAlbumId) -> {
			try {
				long albumId;
				try {
					albumId = Long.parseLong(strAlbumId);
				}
				catch(Exception e) {
					throw new IdNotExistedException()
					.set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName())
					.set(ApiException.Metadata.ID, strAlbumId);
				}
				
				Album album = albumMapper.getById(albumId);
				
				if(album == null) {
					throw new IdNotExistedException()
					.set(ApiException.Metadata.ENTITY_NAME, Album.class.getSimpleName())
					.set(ApiException.Metadata.ID, albumId);
				}
			}
			catch(Exception e) {
				throw new RuntimeException(e);
			}
		});
	}
}
