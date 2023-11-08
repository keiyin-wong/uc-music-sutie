package com.unified.music.batch.profile.job;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.configuration.JobLocator;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.NoSuchJobException;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.scheduling.quartz.QuartzJobBean;

import java.util.Date;
import java.util.Map;
import java.util.Map.Entry;

@DisallowConcurrentExecution
public class JobLauncherDetails extends QuartzJobBean{


    /**
     * Special key in job data map for the name of a job to run.
     */
    static final String JOB_NAME = "jobName";

    private static Logger logger = LoggerFactory.getLogger(JobLauncherDetails.class);

    private JobLocator jobLocator;

    private JobLauncher jobLauncher;

    @Override
    protected void executeInternal(JobExecutionContext context) {
        Map<String, Object> jobDataMap = context.getMergedJobDataMap();
        String jobName = (String) jobDataMap.get(JOB_NAME);
        logger.info("Quartz trigger firing with Spring Batch jobName="+jobName);
        JobParameters jobParameters = getJobParametersFromJobMap(jobDataMap);
        try {
            jobLauncher.run(jobLocator.getJob(jobName), jobParameters);
        }
        catch (JobExecutionAlreadyRunningException e) {
            logger.error("Job already running. ", e);

        } catch (JobRestartException e) {
            logger.error("Job restart exception. ", e);

        } catch (JobInstanceAlreadyCompleteException e) {
            logger.error("Job already completed. ", e);

        } catch (JobParametersInvalidException e) {
            logger.error("Job parameters invalid. ", e);
        } catch (NoSuchJobException e) {
            logger.error("No such job. ", e);
        }

    }

    /*
     * Copy parameters that are of the correct type over to
     * {@link JobParameters}, ignoring jobName.
     *
     * @return a {@link JobParameters} instance
     */
    private JobParameters getJobParametersFromJobMap(Map<String, Object> jobDataMap) {

        JobParametersBuilder builder = new JobParametersBuilder();

        for (Entry<String, Object> entry : jobDataMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String && !JOB_NAME.equals(key)) {
                builder.addString(key, (String) value);
            } else if (value instanceof Float || value instanceof Double) {
                builder.addDouble(key, ((Number) value).doubleValue());
            } else if (value instanceof Integer || value instanceof Long) {
                builder.addLong(key, ((Number)value).longValue());
            } else if (value instanceof Date) {
                builder.addDate(key, (Date) value);
            }
        }

        long timestamp = new Date().getTime();
        builder.addString("launch.timestamp", String.valueOf(timestamp));

        return builder.toJobParameters();

    }


    /**
     * Public setter for the {@link JobLocator}.
     * @param jobLocator the {@link JobLocator} to set
     */
    public void setJobLocator(JobLocator jobLocator) {
        this.jobLocator = jobLocator;
    }

    /**
     * Public setter for the {@link JobLauncher}.
     * @param jobLauncher the {@link JobLauncher} to set
     */
    public void setJobLauncher(JobLauncher jobLauncher) {
        this.jobLauncher = jobLauncher;
    }

}
