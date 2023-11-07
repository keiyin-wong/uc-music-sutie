package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.core.dao.mapper.GenreMapper;
import com.unified.music.entities.genre.Genre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class GenreBatchValidator {

    @Autowired
    GenreMapper genreMapper;

    public void validateIds(String genreIds){

        List<String> genreIdStringList = Arrays.asList(genreIds.split(","));

        genreIdStringList.stream().forEach((String genreIdString) -> {

            try {

                long genreId;

                try {
                    genreId = Long.parseLong(genreIdString);
                }
                catch(Exception e){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName())
                            .set(ApiException.Metadata.ID, genreIdString);
                }

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                Genre genre = genreMapper.getById(genreId);

                if(genre == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Genre.class.getSimpleName())
                            .set(ApiException.Metadata.ID, genreId);
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }

}
