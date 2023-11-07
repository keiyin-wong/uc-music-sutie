package com.unified.music.api.resources;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.responsebuilder.callhistory.CallHistoryResponseBuilder;
import com.unified.music.api.validator.ProfileExtensionValidator;
import com.unified.music.entities.callhistory.CallHistory;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.CallHistoryMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Path("service/{"+MusicSuiteConstants.SERVICE_CODE+"}/profile/{"+MusicSuiteConstants.MSISDN+"}/call-history")
@Api(value = "Call History Services", produces = MediaType.APPLICATION_JSON_VALUE)
public class CallHistoryResource {

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    @Autowired
    CallHistoryMapper callHistoryMapper;

    @Autowired
    CallHistoryResponseBuilder callHistoryResponseBuilder;

    private Logger logger = LoggerFactory.getLogger(this.getClass());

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
    @Path("/caller")
    public ApiResponse<List<CallHistory>> getByServiceAsCaller(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
            ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<List<CallHistory>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<CallHistory> callHistoryList = callHistoryMapper.getByCallerMsisdnAndServiceId(msisdn, service.getId());

        response.setData(callHistoryList.stream().map((CallHistory ch) -> {

            try {
                return callHistoryResponseBuilder.build(ch);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

    @GET
    @Path("/callee")
    public ApiResponse<List<CallHistory>> getByServiceAsCallee(
            @ApiParam(required = true)
            @HeaderParam(MusicSuiteConstants.REFERENCE_ID) String referenceId,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.SERVICE_CODE) String serviceCode,
            @ApiParam(required = true)
            @PathParam(MusicSuiteConstants.MSISDN) long msisdn
    ) throws Exception {

        logger.info("Start method: {}. {}",
                new Object(){}.getClass().getEnclosingMethod().getName(),
                StringUtils.join(Arrays.asList(
                        "serviceCode="+serviceCode,
                        "msisdn="+msisdn
                ), ',')
        );

        ApiResponse<List<CallHistory>> response = new ApiResponse<>();

        Service service = MusicSuiteConstants.SERVICE_MAP.get(serviceCode);

        List<CallHistory> callHistoryList = callHistoryMapper.getByCalleeMsisdnAndServiceId(msisdn, service.getId());

        response.setData(callHistoryList.stream().map((CallHistory ch) -> {

            try {
                return callHistoryResponseBuilder.build(ch);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }

        }).collect(Collectors.toList()));

        return response;

    }

}
