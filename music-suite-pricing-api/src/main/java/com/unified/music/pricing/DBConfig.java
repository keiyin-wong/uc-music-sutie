package com.unified.music.pricing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@MapperScan(basePackages = {
		"com.unified.music.core.dao.mapper",
		"com.unified.music.pricing"
		})
public class DBConfig {

    @Value("${music.core.datasource.url}")
    private String url;

    @Value("${music.core.datasource.username}")
    private String username;

    @Value("${music.core.datasource.password}")
    private String password;

    @Value("${music.core.datasource.driver-class-name}")
    private String driverClassName;

    @Value("${music.core.datasource.dbcp2.initial-size}")
    private int initialSize;

    @Value("${music.core.datasource.dbcp2.min-idle}")
    private int minIdle;

    @Value("${music.core.datasource.dbcp2.max-idle}")
    private int maxIdle;

    @Value("${music.core.datasource.dbcp2.max-total}")
    private int maxTotal;

    @Value("${music.core.datasource.dbcp2.pool-prepared-statements}")
    private boolean poolPreparedStatements;

    @Value("${music.core.datasource.dbcp2.test-while-idle}")
    private boolean testWhileIdle;

    @Value("${music.core.datasource.dbcp2.test-on-borrow}")
    private boolean testOnBorrow;

    @Value("${music.core.datasource.dbcp2.validation-query}")
    private String validationQuery;

    @Value("${music.core.datasource.dbcp2.num-tests-per-eviction-run}")
    private int numTestsPerEvictionRun;

    @Value("${music.core.datasource.dbcp2.min-evictable-idle-time-millis}")
    private int minEvictableIdleTimeMillis;

    @Value("${music.core.datasource.dbcp2.time-between-eviction-runs-millis}")
    private int timeBetweenEvictionRunsMillis;

    @Value("${music.core.datasource.dbcp2.default-auto-commit}")
    private boolean defaultAutoCommit;
    
    @Value("${music.core.mapper-locations}")
    private String mapperLocations;

    @Bean(name="musicCoreDataSource",destroyMethod = "")
    @Primary
    public DataSource getDataSource() {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName(this.driverClassName);
        dataSource.setUrl(this.url);
        dataSource.setUsername(this.username);
        dataSource.setPassword(this.password);
        dataSource.setInitialSize(this.initialSize);
        dataSource.setMinIdle(this.minIdle);
        dataSource.setMaxIdle(this.maxIdle);
        dataSource.setMaxTotal(this.maxTotal);
        dataSource.setPoolPreparedStatements(this.poolPreparedStatements);
        dataSource.setTestWhileIdle(this.testWhileIdle);
        dataSource.setTestOnBorrow(this.testOnBorrow);
        dataSource.setValidationQuery(this.validationQuery);
        dataSource.setNumTestsPerEvictionRun(this.numTestsPerEvictionRun);
        dataSource.setMinEvictableIdleTimeMillis(this.minEvictableIdleTimeMillis);
        dataSource.setTimeBetweenEvictionRunsMillis(this.timeBetweenEvictionRunsMillis);
        dataSource.setDefaultAutoCommit(defaultAutoCommit);

        return dataSource;

    }

    @Bean(name="sqlSessionFactory")
    public SqlSessionFactory getSqlSessionFactory() throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(getDataSource());
        sqlSessionFactoryBean.setMapperLocations(getAllMapperLocations(this.mapperLocations));
        return sqlSessionFactoryBean.getObject();
    }

    private Resource[] getAllMapperLocations(String mapperLocations) throws IOException {
    	ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver(this.getClass().getClassLoader());
    	List<String> mapperLocationList = Arrays.asList(mapperLocations.trim().split(","));
    	List<Resource> resources = new ArrayList<>();
    	for (String mapperLocation : mapperLocationList) {
    		resources.addAll(Arrays.asList(resolver.getResources(mapperLocation)));
		}
    	return resources.toArray(new Resource[mapperLocationList.size()]);
    }
    
}
