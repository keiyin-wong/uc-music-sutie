package com.unified.music.api.responsebuilder.album;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.responsebuilder.artist.ArtistResponseBuilder;
import com.unified.music.api.responsebuilder.genre.GenreResponseBuilder;
import com.unified.music.api.responsebuilder.tag.TagResponseBuilder;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.album.Album;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.stream.Collectors;

@Component
public class AlbumResponseBuilder {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    FileUrlResolver fileUrlResolver;

    @Autowired
    ArtistResponseBuilder artistResponseBuilder;

    @Autowired
    GenreResponseBuilder genreResponseBuilder;

    @Autowired
    TagResponseBuilder tagResponseBuilder;

    public Album build(Album album) throws Exception {

        if(album != null){

            if(album.getPrompt().getPromptFile() != null){

                if(new File(FileNameResolver.resolveFileName(album.getPrompt().getPromptFile())).exists()){
//                    album.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/album/"+album.getId()+"/promptFile"));
                	album.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + album.getPrompt().getPromptFile());
                }

            }


            album.getPictureList().stream().forEach(p -> {
                if(p.getPictureFile() != null){
                    if(new File(FileNameResolver.resolveFileName(p.getPictureFile())).exists()){
//                        p.setPictureUrl(fileUrlResolver.resolveUrl("/album/"+album.getId()+"/picture/"+p.getId()));
                    	p.setPictureUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + p.getPictureFile());
                    }

                }

            });

            album.getTranslationList().stream().forEach(t -> {

                if(t.getPrompt().getPromptFile() != null){

                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
//                        t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/album/"+album.getId()+"/translation/"+t.getId()+"/promptFile"));
                    	t.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + t.getPrompt().getPromptFile());
                    }


                }

            });

            if(album.getArtistList() != null && !album.getArtistList().isEmpty()){

                album.setArtistList(album.getArtistList().stream().map(a -> {

                    try {
                        return artistResponseBuilder.build(a);
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }

            if(album.getGenreList() != null && !album.getGenreList().isEmpty()){

                album.setGenreList(album.getGenreList().stream().map(g -> {

                    try {
                        return genreResponseBuilder.build(g);
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }

            if(album.getTagList() != null && !album.getTagList().isEmpty()){

                album.setTagList(album.getTagList().stream().map(t -> {

                    try {
                        return tagResponseBuilder.build(t);
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }

        }

        return album;

    }

}
