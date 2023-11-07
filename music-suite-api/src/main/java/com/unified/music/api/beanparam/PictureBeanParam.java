package com.unified.music.api.beanparam;

import com.unified.music.entities.Picture;
import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;

import java.io.InputStream;

@ToString
public class PictureBeanParam {

	@ApiParam(required = false)
	@FormDataParam("pictureType")
	private Picture.PictureType pictureType;
	
    @ApiParam(required = false)
    @FormDataParam("pictureFile")
    private InputStream pictureFileInputStream;

    @FormDataParam("pictureFile")
    private FormDataContentDisposition pictureFileContentDisposition;

    @ApiParam(required = false)
    @FormDataParam("reset")
    private boolean reset = false;

    public InputStream getPictureFileInputStream() {
        return pictureFileInputStream;
    }

    public void setPictureFileInputStream(InputStream pictureFileInputStream) {
        this.pictureFileInputStream = pictureFileInputStream;
    }

    public FormDataContentDisposition getPictureFileContentDisposition() {
        return pictureFileContentDisposition;
    }

    public void setPictureFileContentDisposition(FormDataContentDisposition pictureFileContentDisposition) {
        this.pictureFileContentDisposition = pictureFileContentDisposition;
    }

    public Picture.PictureType getPictureType() {
        return pictureType;
    }

    public void setPictureType(Picture.PictureType pictureType) {
        this.pictureType = pictureType;
    }

    public boolean isReset() {
        return reset;
    }

    public void setReset(boolean reset) {
        this.reset = reset;
    }
}
