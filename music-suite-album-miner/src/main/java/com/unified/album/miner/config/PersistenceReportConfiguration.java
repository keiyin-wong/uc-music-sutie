package com.unified.album.miner.config;

import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@PropertySource({"classpath:core.properties"})
@EnableJpaRepositories(basePackages = "com.unified.album.miner.dao.report", entityManagerFactoryRef = "reportEntityManager", transactionManagerRef = "reportTransactionManager")
public class PersistenceReportConfiguration {
    @Autowired
    private Environment env;

    public PersistenceReportConfiguration() {
        super();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean reportEntityManager() {
        final LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(reportDataSource());
        em.setPackagesToScan("com.unified.album.miner.model.report");

        final HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        final HashMap<String, Object> properties = new HashMap<String, Object>();
        properties.put("hibernate.hbm2ddl.auto", env.getProperty("hibernate.hbm2ddl.auto"));
        properties.put("hibernate.dialect", env.getProperty("hibernate.dialect"));
        em.setJpaPropertyMap(properties);

        return em;
    }
    
    
    @Bean
    public DataSource reportDataSource() {
  
        DriverManagerDataSource dataSource
          = new DriverManagerDataSource();
        dataSource.setDriverClassName(
          env.getProperty("hibernate.dialect"));
        dataSource.setUrl(env.getProperty("report.db.url"));
        dataSource.setUsername(env.getProperty("report.db.username"));
        dataSource.setPassword(env.getProperty("report.db.password"));
 
        return dataSource;
    }

    @Bean
    public PlatformTransactionManager reportTransactionManager() {
        final JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(reportEntityManager().getObject());
        return transactionManager;
    }

}
