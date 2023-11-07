package com.unified.music.api.responsebuilder.genre;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.core.dao.mapper.GenreMapper;
import com.unified.music.entities.genre.Genre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class GenreResponseBuilder {

    @Autowired
    private FileUrlResolver fileUrlResolver;
    
    @Autowired
    private GenreMapper genreMapper;

    public Genre build(Genre genre) throws Exception {

        if(genre != null){
            if(genre.getPrompt() != null && genre.getPrompt().getPromptFile() != null){
                if(new File(FileNameResolver.resolveFileName(genre.getPrompt().getPromptFile())).exists()){
//                    genre.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/genre/"+genre.getId()+"/promptFile"));
                	genre.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + genre.getPrompt().getPromptFile());
                }
            }

            genre.getTranslationList().stream().forEach(t -> {
                if(t.getPrompt() != null && t.getPrompt().getPromptFile() != null){
                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
//                        t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/genre/"+genre.getId()+"/translation/"+t.getId()+"/promptFile"));
                    	t.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + t.getPrompt().getPromptFile());
                    }
                }
            });
            
            if (genre.getParentGenreId() != null && genre.getParentGenreId() > 0) {
            	Genre parentGenre = genreMapper.getById(genre.getParentGenreId());
            	if (parentGenre != null) {
            		genre.setParentGenreName(parentGenre.getName());
            	}
            }
        }
        return genre;
    }
}
