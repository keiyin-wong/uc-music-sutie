package com.unified.music.api.resources;

import com.unified.music.api.beanparam.PaginationBeanParam;
import com.unified.music.api.beanparam.PromptBeanParam;
import com.unified.music.api.beanparam.language.LanguageBeanParam;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.api.model.ApiPagination;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.utils.FileUploader;
import com.unified.music.api.utils.extractor.FileTypeExtractor;
import com.unified.music.api.validator.FileTypeValidator;
import com.unified.music.core.dao.mapper.LanguageMapper;
import com.unified.music.entities.language.Language;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.glassfish.jersey.media.multipart.FormDataContentDisposition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import java.util.Arrays;
import java.util.List;

/*
* Note:
* consider to break this class into a reusable class, inside a lib maybe?
*
* */
@Component
@Path("language")
@Api(value = "Language Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class LanguageResource {

    @Autowired
    LanguageMapper languageMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private String getFullPromptPath(Language language, FormDataContentDisposition contentDisposition){

        return MusicSuiteConstants.LANGUAGE_PROMPT_PATH + language.getLanguageCode() + "-" + language.getCountryCode() + "." + FileTypeExtractor.extractFileTypeFromContentDisposition(contentDisposition);

    }

    /*
    * try to use AOP for:
    * - logging purposes, for before and after method, adding and clearing MDC
    * - msisdn regex or country code validation
    * - set reference id to response
    * - exception handling
    * - mapper method, before and after
    *
    * */
    @GET
    @Path("/all")
    public ApiResponse<ApiPagination<Language>> getAll(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @BeanParam PaginationBeanParam paginationBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(paginationBeanParam.toString()), ','));

        ApiResponse<ApiPagination<Language>> response = new ApiResponse<>();

        ApiPagination<Language> pagination = new ApiPagination<>();
        pagination.setPageNumber(paginationBeanParam.getPageNumber() == null ? 1 : paginationBeanParam.getPageNumber());
        pagination.setTotalRecords(languageMapper.countAll());
        pagination.setPageSize(paginationBeanParam.getPageSize() == null ? pagination.getTotalRecords() : paginationBeanParam.getPageSize());
        pagination.setTotalPages(pagination.getPageSize() == null ? 1 : (int)Math.ceil(pagination.getTotalRecords() / (double) pagination.getPageSize()));

        List<Language> languageList = languageMapper.getAll(paginationBeanParam.getLimit(), paginationBeanParam.getOffset());
        pagination.setList(languageList);

        response.setData(pagination);

        return response;

    }

    @GET
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Language> getById(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList("id="+id), ',')
        );

        ApiResponse<Language> response = new ApiResponse<>();

        Language selected = languageMapper.getById(id);

        response.setData(selected);

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}/validate")
    public ApiResponse<Boolean> validateUpdate(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) long id,
            @BeanParam LanguageBeanParam languageBeanParam,
            @BeanParam PromptBeanParam promptBeanParam
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        languageBeanParam.toString(),
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(true);

        Language selected = languageMapper.getById(id);

        if(selected == null){
            throw new IdNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Language.class.getSimpleName())
                    .set(ApiException.Metadata.ID, id);
        }

        if(promptBeanParam.getPromptFileInputStream() != null){

            String fileType = FileTypeExtractor.extractFileTypeFromContentDisposition(promptBeanParam.getPromptFileContentDisposition());

            FileTypeValidator.validatePromptFile(fileType);
        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }

    @PUT
    @Consumes(MediaType.MULTIPART_FORM_DATA_VALUE)
    @Path("/{"+MusicSuiteConstants.ID+"}")
    public ApiResponse<Boolean> update(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.ID) int id,
            @BeanParam LanguageBeanParam languageBeanParam,
            @BeanParam PromptBeanParam promptBeanParam
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "id="+id,
                        languageBeanParam.toString(),
                        promptBeanParam.toString()
                ), ',')
        );

        ApiResponse<Boolean> response = new ApiResponse<>();
        response.setData(this.validateUpdate(referenceId, id, languageBeanParam, promptBeanParam).getData());

        if(response.getData() == true){

            Language selected = languageMapper.getById(id);

            if(languageBeanParam.getName() != null){
                selected.setName(languageBeanParam.getName());
            }

            if(promptBeanParam.getPromptFileInputStream() != null){

                if(selected.getPromptFile() == null || selected.getPromptFile().isEmpty()){
                    String promptFileName = this.getFullPromptPath(selected, promptBeanParam.getPromptFileContentDisposition());
                    selected.getPrompt().setPromptFile(promptFileName);
                }

                FileUploader.uploadFile(selected.getPromptFile(), promptBeanParam.getPromptFileInputStream());
            }

            logger.info("Updating language: "+selected.toString());

            int updated = languageMapper.update(selected);
            response.setData((updated > 0));

        }

        logger.info("Return from method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                response.toString());

        return response;

    }


}
