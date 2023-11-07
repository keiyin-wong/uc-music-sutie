package com.unified.music.api.utils.resolver;

import com.unified.music.api.constants.MusicSuiteConstants;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileNameResolver {

    private static Logger logger = LoggerFactory.getLogger(FileNameResolver.class);

    public static String resolveFileName(String fileName) {
        String actualFileName = MusicSuiteConstants.ROOT_FILE_UPLOAD_PATH + fileName;
        actualFileName = StringUtils.replaceOnce(actualFileName, "//", "/");
        return actualFileName;
    }

    public static String resolveTempFileName(String fileName) {
        String actualFileName = MusicSuiteConstants.ROOT_TEMP_FILE_UPLOAD_PATH + fileName;
        actualFileName = StringUtils.replaceOnce(actualFileName, "//", "/");
        return actualFileName;
    }
}
