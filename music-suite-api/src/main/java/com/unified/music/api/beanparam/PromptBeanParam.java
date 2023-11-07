package com.unified.music.api.beanparam;

import io.swagger.annotations.ApiParam;
import lombok.ToString;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.glassfish.jersey.media.multipart.FormDataParam;

import java.io.InputStream;

@ToString
public class PromptBeanParam {

    @ApiParam(required = false)
    @FormDataParam("promptFile")
    private InputStream promptFileInputStream;

    @ApiParam(required = false)
    @FormDataParam("promptFile")
    private FormDataContentDisposition promptFileContentDisposition;

    public InputStream getPromptFileInputStream() {
        return promptFileInputStream;
    }

    public void setPromptFileInputStream(InputStream promptFileInputStream) {
        this.promptFileInputStream = promptFileInputStream;
    }

    public FormDataContentDisposition getPromptFileContentDisposition() {
        return promptFileContentDisposition;
    }

    public void setPromptFileContentDisposition(FormDataContentDisposition promptFileContentDisposition) {
        this.promptFileContentDisposition = promptFileContentDisposition;
    }
}
