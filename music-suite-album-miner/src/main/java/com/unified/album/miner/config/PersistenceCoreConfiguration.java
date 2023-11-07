package com.unified.album.miner.config;

import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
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
@EnableJpaRepositories(basePackages = "com.unified.album.miner.dao.core", entityManagerFactoryRef = "coreEntityManager", transactionManagerRef = "coreTransactionManager")
public class PersistenceCoreConfiguration {
    @Autowired
    private Environment env;

    public PersistenceCoreConfiguration() {
        super();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean coreEntityManager() {
        final LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(coreDataSource());
        em.setPackagesToScan("com.unified.album.miner.model.core");

        final HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        final HashMap<String, Object> properties = new HashMap<String, Object>();
        properties.put("hibernate.hbm2ddl.auto", env.getProperty("hibernate.hbm2ddl.auto"));
        properties.put("hibernate.dialect", env.getProperty("hibernate.dialect"));
        em.setJpaPropertyMap(properties);

        return em;
    }
    
    
    @Bean
    public DataSource coreDataSource() {
  
        DriverManagerDataSource dataSource
          = new DriverManagerDataSource();
        dataSource.setDriverClassName(
          env.getProperty("hibernate.dialect"));
        dataSource.setUrl(env.getProperty("core.db.url"));
        dataSource.setUsername(env.getProperty("core.db.username"));
        dataSource.setPassword(env.getProperty("core.db.password"));
 
        return dataSource;
    }

    @Bean
    public PlatformTransactionManager coreTransactionManager() {
        final JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(coreEntityManager().getObject());
        return transactionManager;
    }

}
