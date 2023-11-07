package com.unified.music.api.validator;

import com.unified.music.api.constants.MusicSuiteConstants;

import java.awt.image.BufferedImage;

public class FileSizeValidator {

    public static boolean isValidAlbumPictureFileSize(BufferedImage albumPictureBufferedImage){

        if(albumPictureBufferedImage != null){

            int albumPictureFileWidth = albumPictureBufferedImage.getWidth();
            int albumPictureFileHeight = albumPictureBufferedImage.getHeight();

            if(albumPictureFileWidth < MusicSuiteConstants.ALBUM_PICTURE_MIN_WIDTH){
                return false;
            }

            if(albumPictureFileWidth > MusicSuiteConstants.ALBUM_PICTURE_MAX_WIDTH){
                return false;
            }

            if(albumPictureFileHeight < MusicSuiteConstants.ALBUM_PICTURE_MIN_HEIGHT){
                return false;
            }

            if(albumPictureFileHeight > MusicSuiteConstants.ALBUM_PICTURE_MAX_HEIGHT){
                return false;
            }

            return true;

        }
        else {
            return false;
        }

    }


    public static boolean isValidArtistPictureFileSize(BufferedImage artistPictureBufferedImage){

        if(artistPictureBufferedImage != null){

            int artistPictureFileWidth = artistPictureBufferedImage.getWidth();
            int artistPictureFileHeight = artistPictureBufferedImage.getHeight();

            if(artistPictureFileWidth < MusicSuiteConstants.ARTIST_PICTURE_MIN_WIDTH){
                return false;
            }

            if(artistPictureFileWidth > MusicSuiteConstants.ARTIST_PICTURE_MAX_WIDTH){
                return false;
            }

            if(artistPictureFileHeight < MusicSuiteConstants.ARTIST_PICTURE_MIN_HEIGHT){
                return false;
            }

            if(artistPictureFileHeight > MusicSuiteConstants.ARTIST_PICTURE_MAX_HEIGHT){
                return false;
            }

            return true;

        }
        else {
            return false;
        }

    }

}
