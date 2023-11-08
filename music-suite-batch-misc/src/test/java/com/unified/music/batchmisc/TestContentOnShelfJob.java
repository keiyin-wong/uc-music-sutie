package com.unified.music.batchmisc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.is;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import javax.sql.DataSource;

import org.apache.ibatis.cursor.Cursor;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import org.assertj.core.util.Arrays;
import org.junit.After;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mybatis.spring.batch.MyBatisPagingItemReader;
import org.mybatis.spring.batch.builder.MyBatisPagingItemReaderBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobInstance;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.configuration.support.JobRegistryBeanPostProcessor;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.test.AssertFile;
import org.springframework.batch.test.JobLauncherTestUtils;
import org.springframework.batch.test.JobRepositoryTestUtils;
import org.springframework.batch.test.context.SpringBatchTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ImportResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.support.DependencyInjectionTestExecutionListener;
import org.springframework.test.context.support.DirtiesContextTestExecutionListener;

import com.unified.music.batchmisc.repository.ContentOnShelfMapper;
import com.unified.music.batchmisc.repository.DownloadQueueCleanUpMapper;
import com.unified.music.batchmisc.task.onshelf.OnShelfWriter;

@SpringBatchTest
@ExtendWith(SpringExtension.class)
@EnableAutoConfiguration
@ImportResource(locations = { 
		"classpath:ac/app_context_common.xml",
		"classpath:ac/db/**/*.xml",
		"classpath:ac/task/contentOnShelfTask.xml",
		"classpath:dao/*.xml" })
@TestExecutionListeners({ DependencyInjectionTestExecutionListener.class, DirtiesContextTestExecutionListener.class })
@DirtiesContext(classMode = ClassMode.AFTER_CLASS)
public class TestContentOnShelfJob {

	@Mock
	private OnShelfWriter writer;

	@Mock
	private SqlSessionFactory sqlSessionFactory;

	@Mock
	private SqlSession sqlSession;

	@Mock
	private DataSource dataSource;

	@Mock
	private Cursor<Object> cursor;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private JobLauncherTestUtils jobLauncherTestUtils;

	@Autowired
	private JobRepositoryTestUtils jobRepositoryTestUtils;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.initMocks(this);

		Configuration configuration = new Configuration();
		Environment environment = new Environment("unittest", new JdbcTransactionFactory(), dataSource);
		configuration.setEnvironment(environment);
		Mockito.when(this.sqlSessionFactory.getConfiguration()).thenReturn(configuration);
		Mockito.when(this.sqlSessionFactory.openSession(ExecutorType.BATCH)).thenReturn(this.sqlSession);
		Map<String, Object> parameters = new HashMap<>();
		parameters.put("id", 1);
		parameters.put("_page", 0);
		parameters.put("_pagesize", 10);
		parameters.put("_skiprows", 0);
		Mockito.when(this.sqlSession.selectList("getContentIdToOnShelf", parameters)).thenReturn(getContentIds());
	}

	@After
	public void cleanUp() {
		jobRepositoryTestUtils.removeJobExecutions();
	}

	@Test
	void testDummyJobLaunch() throws Exception {
		// given

		// when
		JobExecution jobExecution = jobLauncherTestUtils.launchJob();
		JobInstance actualJobInstance = jobExecution.getJobInstance();
		ExitStatus actualJobExitStatus = jobExecution.getExitStatus();

		// then
		assertThat(actualJobInstance.getJobName()).isEqualTo("contentOnShelfJobFlow");
		assertThat(actualJobExitStatus.getExitCode()).isEqualTo("COMPLETED");
	}

	@Test
	void testWriterSuccess() throws Exception {
		// given
		MyBatisPagingItemReader<Long> itemReader = new MyBatisPagingItemReaderBuilder<Long>()
				.sqlSessionFactory(this.sqlSessionFactory).queryId("getContentIdToOnShelf")
				.parameterValues(Collections.singletonMap("scanFutureReleaseDateMinutes", 2)).maxItemCount(10).build();
		itemReader.afterPropertiesSet();

		// when
		ExecutionContext executionContext = new ExecutionContext();
		itemReader.open(executionContext);

		while (itemReader.read() != null) {
			assertThat(itemReader.read()).isBetween(1L, 20L);
		}

		itemReader.update(executionContext);

		// then
		assertThat(executionContext.getInt("MyBatisPagingItemReader.read.count.max")).isEqualTo(10);
		assertThat(itemReader.read()).isNull();
	}
	
	// TODO ApiException test

	private List<Object> getContentIds() {
		return LongStream.range(1, 20).boxed().collect(Collectors.toList());
	}
}
