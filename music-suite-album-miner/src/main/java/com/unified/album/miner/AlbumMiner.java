package com.unified.album.miner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;
import org.springframework.scheduling.annotation.EnableScheduling;


/**
 * @author rian
 */
@SpringBootApplication
@EnableScheduling
public class AlbumMiner {
	
	private static final Logger logger = LoggerFactory.getLogger(AlbumMiner.class);
	
    public static void main(String[] args) {
        System.setProperty("spring.config.name", "core");
        SpringApplication app = new SpringApplication(AlbumMiner.class);
        app.setBannerMode(Banner.Mode.OFF);
		app.run(args);
    }

}
