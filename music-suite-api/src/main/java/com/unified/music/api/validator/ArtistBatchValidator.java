package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.core.dao.mapper.ArtistMapper;
import com.unified.music.entities.artist.Artist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class ArtistBatchValidator {

    @Autowired
    ArtistMapper artistMapper;

    public void validateIds(String artistIds){

        List<String> artistIdStringList = Arrays.asList(artistIds.split(","));

        artistIdStringList.stream().forEach((String strArtistId) -> {

            try {

                long artistId;

                try {
                    artistId = Long.parseLong(strArtistId);
                }
                catch(Exception e){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
                            .set(ApiException.Metadata.ID, strArtistId);
                }

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                Artist artist = artistMapper.getById(artistId);

                if(artist == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Artist.class.getSimpleName())
                            .set(ApiException.Metadata.ID, artistId);
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }

}
