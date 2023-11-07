package com.unified.music.api.responsebuilder;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.Chart;
import com.unified.music.entities.album.Album;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class AlbumChartResponseBuilder {

    @Autowired
    FileUrlResolver fileUrlResolver;

    public Chart<Album> build(Chart<Album> albumChart) throws Exception {

        if(albumChart != null){

            if(albumChart.getPrompt().getPromptFile() != null){

                if(new File(FileNameResolver.resolveFileName(albumChart.getPrompt().getPromptFile())).exists()){
                    albumChart.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/chart/album/"+albumChart.getId()+"/promptFile"));
                }

            }


        }

        return albumChart;

    }

}
