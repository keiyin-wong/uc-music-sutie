package com.unified.music.api.responsebuilder.advertisement;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.advertisement.Advertisement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class AdvertisementResponseBuilder {

    @Autowired
    FileUrlResolver fileUrlResolver;

    public Advertisement build(Advertisement advertisement) throws Exception {

        if(advertisement != null){

            if(advertisement.getFile() != null){

                if(new File(FileNameResolver.resolveFileName(advertisement.getFile())).exists()){
                    advertisement.setUrl(fileUrlResolver.resolveUrl("/advertisement/"+advertisement.getId()+"/file"));
                }

            }


        }

        return advertisement;

    }

}
