package com.unified.music.api.utils.extractor;

import com.nimbusds.jwt.JWT;
import com.nimbusds.jwt.JWTParser;
import java.text.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UsernameExtractor {
	
	private static Logger logger = LoggerFactory.getLogger(UsernameExtractor.class);

    public static String extractUsername(String authorization) throws ParseException {
        JWT jwtObject = JWTParser.parse(authorization);
        String username = (String)jwtObject.getJWTClaimsSet().getClaim("preferred_username");
        return username;
    }
}
