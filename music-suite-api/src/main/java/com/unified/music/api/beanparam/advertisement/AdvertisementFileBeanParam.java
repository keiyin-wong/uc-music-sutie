package com.unified.music.api.beanparam.advertisement;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;

import java.io.InputStream;

@ToString
public class AdvertisementFileBeanParam {

    @ApiParam(required = false)
    @FormDataParam("file")
    private InputStream fileInputStream;

    @FormDataParam("file")
    private FormDataContentDisposition fileContentDisposition;

    public InputStream getFileInputStream() {
        return fileInputStream;
    }

    public void setFileInputStream(InputStream fileInputStream) {
        this.fileInputStream = fileInputStream;
    }

    public FormDataContentDisposition getFileContentDisposition() {
        return fileContentDisposition;
    }

    public void setFileContentDisposition(FormDataContentDisposition fileContentDisposition) {
        this.fileContentDisposition = fileContentDisposition;
    }
}
