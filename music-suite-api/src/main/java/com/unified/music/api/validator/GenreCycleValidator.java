package com.unified.music.api.validator;

import java.util.Objects;

import com.unified.music.entities.genre.Genre;

public class GenreCycleValidator {

    public static boolean isCycleDetected(Genre genre, Genre otherGenre){

        if(otherGenre == null){
            return false;
        }
        else {

            boolean isCycleDetected = false;

            Genre tempParent = new Genre();
            tempParent.setId(otherGenre.getId());

            do {

                if( Objects.equals(tempParent.getId(), genre.getId())){
                    isCycleDetected = true;
                    break;
                }

                tempParent.setId(tempParent.getParentGenreId());

            } while(tempParent != null);

            return isCycleDetected;

        }

    }

}
