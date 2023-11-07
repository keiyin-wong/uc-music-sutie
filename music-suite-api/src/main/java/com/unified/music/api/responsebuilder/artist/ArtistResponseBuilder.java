package com.unified.music.api.responsebuilder.artist;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.responsebuilder.genre.GenreResponseBuilder;
import com.unified.music.api.responsebuilder.tag.TagResponseBuilder;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.artist.Artist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.stream.Collectors;

@Component
public class ArtistResponseBuilder {

    @Autowired
    private FileUrlResolver fileUrlResolver;

    @Autowired
    private GenreResponseBuilder genreResponseBuilder;

    @Autowired
    private TagResponseBuilder tagResponseBuilder;

    public Artist build(Artist artist) throws Exception {

        if(artist != null){

            if(artist.getPrompt().getPromptFile() != null){
                if(new File(FileNameResolver.resolveFileName(artist.getPrompt().getPromptFile())).exists()){
//                    artist.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/artist/"+artist.getId()+"/promptFile"));
                	artist.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + artist.getPrompt().getPromptFile());
                }
            }

            artist.getPictureList().stream().forEach(p -> {

                if(p.getPictureFile() != null && new File(FileNameResolver.resolveFileName(p.getPictureFile())).exists()){
                  p.setPictureUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + p.getPictureFile());
                }


            });

            artist.getTranslationList().stream().forEach(t -> {

                if(t.getPrompt().getPromptFile() != null){

                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
//                        t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/artist/"+artist.getId()+"/translation/"+t.getId()+"/promptFile"));
                    	t.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + t.getPrompt().getPromptFile());
                    }


                }

            });

            if(artist.getGenreList() != null && !artist.getGenreList().isEmpty()){

                artist.setGenreList(artist.getGenreList().stream().map(g -> {

                    try {
                        return genreResponseBuilder.build(g);
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }

            if(artist.getTagList() != null && !artist.getTagList().isEmpty()){

                artist.setTagList(artist.getTagList().stream().map(t -> {

                    try {
                        return tagResponseBuilder.build(t);
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }

        }

        return artist;

    }

}
