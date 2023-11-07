package com.unified.music.daemon.task.renewalreminder.content;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ChunkListener;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.beans.factory.annotation.Value;

public class RenewalReminderContentChunkListener implements ChunkListener {

    @Value("${renewal.reminder.content.chunk.delay_interval:0}")
    private long chunkDelayInterval;

    private final static Logger logger = LoggerFactory.getLogger(RenewalReminderContentChunkListener.class);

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
