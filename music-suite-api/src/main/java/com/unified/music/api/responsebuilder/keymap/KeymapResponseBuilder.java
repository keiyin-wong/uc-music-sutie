package com.unified.music.api.responsebuilder.keymap;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.keymap.KeymapPart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class KeymapResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    public Keymap build(Keymap keymap) throws Exception {

        if(keymap != null){

            keymap.setKeymapPartList(keymap.getKeymapPartList().stream()
                    .map((KeymapPart kp) -> {

                        try {

                            kp.setCollection(collectionResponseBuilder.build(kp.getCollection()));

                            return kp;

                        } catch(Exception e){
                            throw new RuntimeException(e);
                        }

                    }).collect(Collectors.toList()));

        }

        return keymap;

    }

}
