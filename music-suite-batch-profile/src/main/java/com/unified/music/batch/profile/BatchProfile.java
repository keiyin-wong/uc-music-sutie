package com.unified.music.batch.profile;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BatchProfile {
    private final static Logger logger = LoggerFactory.getLogger(BatchProfile.class);

    public static void main(String[] args) {

        try {
            logger.info("-------------------------------------");
            logger.info("Music Suite Batch Profile started");
            logger.info("-------------------------------------");

            logger.info("Initializing Context....");
            AbstractApplicationContext context = new ClassPathXmlApplicationContext(new String[]{"classpath:ac/app_context_manager.xml"});
            logger.info("Context Loading Completed.");

            context.registerShutdownHook();
            context.start();

        } catch (Exception e) {
            logger.error("Failed to load context", e);
        }
    }

}
