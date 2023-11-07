package com.unified.music.api.config;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.transaction.managed.ManagedTransactionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.transaction.SpringManagedTransactionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.AdviceMode;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@EnableTransactionManagement
@Configuration
@MapperScan(basePackages = "com.unified.music.profile.dao.mapper", sqlSessionFactoryRef = "musicProfileSqlSessionFactory")
public class MusicProfileDBConfig {

    @Value("${music.profile.datasource.url}")
    private String url;

    @Value("${music.profile.datasource.username}")
    private String username;

    @Value("${music.profile.datasource.password}")
    private String password;

    @Value("${music.profile.datasource.driver-class-name}")
    private String driverClassName;

    @Value("${music.profile.datasource.dbcp2.initial-size}")
    private int initialSize;

    @Value("${music.profile.datasource.dbcp2.min-idle}")
    private int minIdle;

    @Value("${music.profile.datasource.dbcp2.max-idle}")
    private int maxIdle;

    @Value("${music.profile.datasource.dbcp2.max-total}")
    private int maxTotal;

    @Value("${music.profile.datasource.dbcp2.pool-prepared-statements}")
    private boolean poolPreparedStatements;

    @Value("${music.profile.datasource.dbcp2.test-while-idle}")
    private boolean testWhileIdle;

    @Value("${music.profile.datasource.dbcp2.test-on-borrow}")
    private boolean testOnBorrow;

    @Value("${music.profile.datasource.dbcp2.validation-query}")
    private String validationQuery;

    @Value("${music.profile.datasource.dbcp2.num-tests-per-eviction-run}")
    private int numTestsPerEvictionRun;

    @Value("${music.profile.datasource.dbcp2.min-evictable-idle-time-millis}")
    private int minEvictableIdleTimeMillis;

    @Value("${music.profile.datasource.dbcp2.time-between-eviction-runs-millis}")
    private int timeBetweenEvictionRunsMillis;

    @Value("${music.profile.datasource.dbcp2.default-auto-commit}")
    private boolean defaultAutoCommit;

    @Value("${music.profile.mapper-locations}")
    private String mapperLocations;
    
    @Value("${music.profile.config-locations}")
    private String configLocations;

    @Bean(name="musicProfileDataSource", destroyMethod = "")
    public DataSource getDataSource() throws Exception {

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
        
        return dataSource;

    }

    @Bean(name="musicProfileSqlSessionFactory")
    public SqlSessionFactory getSqlSessionFactory() throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(getDataSource());
        sqlSessionFactoryBean.setMapperLocations(getResources());
        sqlSessionFactoryBean.setConfigLocation(getConfigResource());
        return sqlSessionFactoryBean.getObject();
    }
    
    @Bean(name = "musicProfileTransactionManager")
    public DataSourceTransactionManager getTransactionManager() throws Exception {
		return new DataSourceTransactionManager(getDataSource());
    }

    private Resource[] getResources() throws Exception {
        return new PathMatchingResourcePatternResolver().getResources(mapperLocations);
    }

    private Resource getConfigResource() throws Exception {
        return new PathMatchingResourcePatternResolver().getResource(configLocations);
    }
}
