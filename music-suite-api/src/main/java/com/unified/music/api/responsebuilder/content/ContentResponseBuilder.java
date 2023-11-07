package com.unified.music.api.responsebuilder.content;

import java.io.File;
import java.util.stream.Collectors;
import org.apache.commons.codec.binary.Hex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.google.common.base.Throwables;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.responsebuilder.album.AlbumResponseBuilder;
import com.unified.music.api.responsebuilder.artist.ArtistResponseBuilder;
import com.unified.music.api.responsebuilder.genre.GenreResponseBuilder;
import com.unified.music.api.responsebuilder.recordlabel.RecordLabelResponseBuilder;
import com.unified.music.api.responsebuilder.tag.TagResponseBuilder;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.api.validator.ContentApprovalValidator;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.ContentBatchWeb;

@Component
public class ContentResponseBuilder {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    FileUrlResolver fileUrlResolver;

    @Autowired
    AlbumResponseBuilder albumResponseBuilder;

    @Autowired
    ArtistResponseBuilder artistResponseBuilder;

    @Autowired
    GenreResponseBuilder genreResponseBuilder;

    @Autowired
    TagResponseBuilder tagResponseBuilder;
    
    @Autowired
    RecordLabelResponseBuilder recordLabelResponseBuilder;

    public Content build(Content content) throws Exception {

        if(content != null){
        	
        	ContentBatchWeb contentBatchWeb = new ContentBatchWeb();
        	contentBatchWeb.setContentId(content.getId());
        	try {
        		contentBatchWeb.setShowCheckbox(ContentApprovalValidator.validateContentApproval(content) && (content.getApprovalStatus().getValue() == 0 || content.getApprovalStatus().getValue() == 4));
        	} catch (Exception e) {
        		contentBatchWeb.setShowCheckbox(false);
        	}
        	content.setContentBatchWeb(contentBatchWeb);
        	
            if(content.getPrompt().getPromptFile() != null){	
                if(new File(FileNameResolver.resolveFileName(content.getPrompt().getPromptFile())).exists()){
//                	String hexPath = Hex.encodeHexString(content.getPrompt().getPromptFile().getBytes("UTF-8"));
//                    content.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/content/play/" + hexPath));
                	
                	content.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + content.getPrompt().getPromptFile());
                }
            }

            content.getTranslationList().stream().forEach(t -> {
            	
                if(t.getPrompt().getPromptFile() != null){
                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
                    	try { 	
//	                    	String hexPath = Hex.encodeHexString(t.getPrompt().getPromptFile().getBytes("UTF-8"));
//	                        t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/content/play/" + hexPath));
                    		
                    		t.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + t.getPrompt().getPromptFile());
                    	}catch (Exception e) {
                    		Throwables.throwIfUnchecked(e);
                            throw new RuntimeException(e);
                    	}
                    }

                }

            });

            content.getContentPreviewList().stream().forEach(cp -> {

                if(cp.getFile() != null){

                    if(new File(FileNameResolver.resolveFileName(cp.getFile())).exists()){
//                        cp.setUrl(fileUrlResolver.resolveUrl("/content/"+content.getId()+"/preview/"+cp.getId()));
//                    	String hexPath = Hex.encodeHexString(cp.getFile().getBytes());
//                    	cp.setUrl(fileUrlResolver.resolveUrl("/content/play/" + hexPath));
                    	
                    	cp.setUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + cp.getFile());
                    }

                }


            });

            content.getContentPlaybackList().stream().forEach(cp -> {
                if(cp.getFile() != null){
                    if(new File(FileNameResolver.resolveFileName(cp.getFile())).exists()){
//                        cp.setUrl(fileUrlResolver.resolveUrl("/content/"+content.getId()+"/playback/"+cp.getId()));
//                    	String hexPath = Hex.encodeHexString(cp.getFile().getBytes());
//                    	cp.setUrl(fileUrlResolver.resolveUrl("/content/play/" + hexPath));
                    	
                    	cp.setUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + cp.getFile());
                    }
                }
            });

            if(content.getAlbumList() != null && !content.getAlbumList().isEmpty()){

                content.setAlbumList(content.getAlbumList().stream().map(o -> {
                    try {
                        return albumResponseBuilder.build(o);
                        //TODO: Add hex to the url path for prompt
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }
                }).collect(Collectors.toList()));
            }

            if(content.getArtistList() != null && !content.getArtistList().isEmpty()){

                content.setArtistList(content.getArtistList().stream().map(a -> {
                    try {
                        return artistResponseBuilder.build(a);
                      //TODO: Add hex to the url path for prompt
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }
                }).collect(Collectors.toList()));

            }

            if(content.getGenreList() != null && !content.getGenreList().isEmpty()){

                content.setGenreList(content.getGenreList().stream().map(g -> {

                    try {
                        return genreResponseBuilder.build(g);
                      //TODO: Add hex to the url path for prompt
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }

            if(content.getTagList() != null && !content.getTagList().isEmpty()){

                content.setTagList(content.getTagList().stream().map(t -> {

                    try {
                        return tagResponseBuilder.build(t);
                      //TODO: Add hex to the url path for prompt
                    } catch(Exception e){
                        throw new RuntimeException(e);
                    }

                }).collect(Collectors.toList()));

            }
            
            if(content.getRecordLabel() != null) {
            	content.setRecordLabel(recordLabelResponseBuilder.build(content.getRecordLabel()));
            	//TODO: Add hex to the url path for prompt
            }
            
            if (content.getApprovalStatusValue() == 1) {
            	content.setRejectedReason(null);
            }

        }

        return content;

    }

}
