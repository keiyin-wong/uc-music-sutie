package com.unified.music.daemon.paging;

import static org.springframework.util.Assert.notNull;
import static org.springframework.util.ClassUtils.getShortName;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.ItemWriteListener;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.batch.item.database.AbstractPagingItemReader;
import org.springframework.beans.factory.InitializingBean;

/**
 * Enhanced {@code ItemReader} for reading database
 * records using MyBatis in a paging fashion and reads last processed item ID from file.
 * <p>
 * Additional query parameter is able to be used in SQL queries: lastItemId
 * <p>
 * <strong>lastItemId</strong>: If no last processed item ID, then null.
 * <p>
 * Recommended SQL pattern in it's simplest form:
 * <p>
 * {@code SELECT * FROM Foo WHERE id &gt; #{lastItemId} LIMIT 0, #{_pagesize}
 * <p>
 * Note: Jdk 1.7 and above
 * <p>
 * Avoids caveats of PagingItemReader on mutable reader source, where some database 
 * records might be skipped due database operations by other parties in same source.
 * <p>
 * Caveat example: given PageSize = 10; Fetched records = 100; Fetched itemIds is 1 to 100;
 * <p>
 * When processing 3rd batch, itemId = 1 is removed from table. The traditional 
 * {@code MyBatisPagingItemReader} will start 4th batch using itemId = 41, skipping itemId 40.
 * 
 * @see MyBatisPagingItemReader
 * @author ym_low
 * 
 * @version 2.0.0
 * @since 2.0.0
 */
public class EnhancedMyBatisPagingItemReader<T> extends AbstractPagingItemReader<T> 
	implements ItemWriteListener<T>, StepExecutionListener, InitializingBean {

	private String queryId;

	private SqlSessionFactory sqlSessionFactory;

	private SqlSessionTemplate sqlSessionTemplate;

	private Map<String, Object> parameterValues;

	private String savedFileLocation;
	private String savedFileName;
	private String idKeyName;

	public EnhancedMyBatisPagingItemReader() {
		setName(getShortName(EnhancedMyBatisPagingItemReader.class));
	}

	/**
	 * Public setter for {@link SqlSessionFactory} for injection purposes.
	 *
	 * @param sqlSessionFactory a factory object for the {@link SqlSession}.
	 */
	public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
		this.sqlSessionFactory = sqlSessionFactory;
	}

	/**
	 * Public setter for the statement id identifying the statement in the SqlMap
	 * configuration file.
	 *
	 * @param queryId the id for the statement
	 */
	public void setQueryId(String queryId) {
		this.queryId = queryId;
	}

	/**
	 * The parameter values to be used for the query execution.
	 *
	 * @param parameterValues the values keyed by the parameter named used in the
	 *                        query string.
	 */
	public void setParameterValues(Map<String, Object> parameterValues) {
		this.parameterValues = parameterValues;
	}

	/**
	 * Check mandatory properties.
	 * 
	 * @see org.springframework.beans.factory.InitializingBean#afterPropertiesSet()
	 */
	@Override
	public void afterPropertiesSet() throws Exception {
		super.afterPropertiesSet();
		notNull(sqlSessionFactory, "A SqlSessionFactory is required.");
		notNull(queryId, "A queryId is required.");
		notNull(savedFileLocation, "A savedFileLocation is required.");
		notNull(savedFileName, "A savedFileName is required.");
		notNull(idKeyName, "A idKeyName is required.");
	}

	@Override
	protected void doReadPage() {
		if (sqlSessionTemplate == null) {
			sqlSessionTemplate = new SqlSessionTemplate(sqlSessionFactory, ExecutorType.BATCH);
		}
		Map<String, Object> parameters = new HashMap<>();
		if (parameterValues != null) {
			parameters.putAll(parameterValues);
		}
		parameters.put("lastItemId", readLastItemId());
		parameters.put("_page", getPage());
		parameters.put("_pagesize", getPageSize());
		parameters.put("_skiprows", getPage() * getPageSize());
		if (results == null) {
			results = new CopyOnWriteArrayList<>();
		} else {
			results.clear();
		}
		results.addAll(sqlSessionTemplate.selectList(queryId, parameters));
	}

	@Override
	public void afterWrite(List<? extends T> items) {
		if(items.isEmpty()) {
			return;
		}
		
		String lastItemId = null;
		if(items.get(0) instanceof Map) {
			List<Map<?, ?>> castedItems = (List<Map<?, ?>>) items;
			lastItemId = String.valueOf(castedItems.get(castedItems.size() - 1).get(idKeyName));
		}
		notNull(lastItemId, "idKeyName: "+idKeyName+" cannot parse corresponding value. Please check idKeyName or SQL.");
		logger.info("Last Item ID: "+lastItemId);
		
		try {
			// Idempotent write for insert or update
			writeFile(lastItemId);
		} catch (IOException e) {
			throw new IllegalStateException("Unable to write lastItemId file", e);
		}
		
	}
	
	@Override
	public ExitStatus afterStep(StepExecution stepExecution) {
		// Reset lastItemId
		try {
			writeFile("");
		} catch (IOException e) {
			throw new IllegalStateException("Unable to write lastItemId file", e);
		}
		return stepExecution.getExitStatus();
	}

	private String readLastItemId() {
		Path targetFile = Paths.get(savedFileLocation, savedFileName);
		// First time run module
		if (!Files.exists(targetFile, LinkOption.NOFOLLOW_LINKS)) {
			return null;
		}
		List<String> lines;
		try {
			lines = Files.readAllLines(targetFile);
		} catch (IOException e) {
			throw new IllegalStateException("Unable to read lastItemId file at: "+targetFile);
		}
		// First batch
		if (lines.isEmpty()) {
			return null;
		}
		logger.info("Picking up items starting from lastItemId: "+lines.get(0));
		// Return one item only
		return lines.get(0);
	}
	
	/**
	 * <p>Writes to a file that contains lines of text. Creates a new file if not exists.
	 * <p>
	 * <p>Takes each string parameters as respective line of content of text file.
	 * <p> 
	 * @param linesOfText
	 * @throws IOException
	 */
	private void writeFile(String text) throws IOException {
		// Create parent directories if not exists
		Path targetFile = Paths.get(savedFileLocation, savedFileName);
		if(targetFile.toFile().getParentFile().mkdirs()) {
			logger.info("Created directories: "+targetFile.toAbsolutePath());
		}
		// Create file if not exists
		if(!Files.exists(targetFile, LinkOption.NOFOLLOW_LINKS)) {
			Files.createFile(targetFile);
			if(targetFile.toFile().exists()) {
				logger.info("File created: "+targetFile);	
			}
		}
		
		// Replace existing text
		try(PrintWriter printWriter = new PrintWriter(new FileWriter(targetFile.toString()))){
			printWriter.print(text);
		}
		
	}
	
	@Override
	protected void doJumpToPage(int itemIndex) {
		// Not Implemented
	}

	@Override
	public void beforeStep(StepExecution stepExecution) {
		// Not Implemented
		
	}

	@Override
	public void beforeWrite(List<? extends T> items) {
		// Not Implemented
		
	}

	@Override
	public void onWriteError(Exception exception, List<? extends T> items) {
		// Not Implemented
	}

	public void setSavedFileLocation(String savedFileLocation) {
		this.savedFileLocation = savedFileLocation;
	}

	public void setSavedFileName(String savedFileName) {
		this.savedFileName = savedFileName;
	}

	public void setIdKeyName(String idKeyName) {
		this.idKeyName = idKeyName;
	}
}
