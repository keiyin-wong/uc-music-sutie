package com.unified.music.daemon.task.renewalreminder.greeting;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ChunkListener;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.beans.factory.annotation.Value;

public class RenewalReminderGreetingChunkListener implements ChunkListener {

    @Value("${renewal.reminder.greeting.chunk.delay_interval:0}")
    private long chunkDelayInterval;

    private final static Logger logger = LoggerFactory.getLogger(RenewalReminderGreetingChunkListener.class);

    public void beforeChunk(ChunkContext chunkContext) {

    }

    public void afterChunk(ChunkContext chunkContext) {
        try {
            // pause and delay next chunk processing
            Thread.sleep(chunkDelayInterval);
        } catch (InterruptedException e) {
            logger.error(e.getMessage(), e);
        }
    }

    public void afterChunkError(ChunkContext chunkContext) {

    }
}
