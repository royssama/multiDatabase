package com.sample.test.common.config.datasource;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.boot.autoconfigure.SpringBootVFS;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.sample.test.kfc.a.jpa.repository",
        entityManagerFactoryRef = "aEntityManagerFactory",
        transactionManagerRef = "aTransactionManager"
)
@MapperScan(
        basePackages = "com.sample.test.kfc.a.mybatis.mapper",
        sqlSessionFactoryRef = "aSqlSessionFactory",
        sqlSessionTemplateRef = "aSqlSessionTemplate"
)
public class ADatabaseConfig {

    @Primary
    @Bean(name = "aDataSourceProperties")
    @ConfigurationProperties(prefix = "spring.datasource.a")
    public DataSourceProperties aDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean(name = "aDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.a.hikari")
    public HikariDataSource aDataSource(
            @Qualifier("aDataSourceProperties") DataSourceProperties properties
    ) {
        return properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Primary
    @Bean(name = "aEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean aEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("aDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .packages("com.sample.test.kfc.a.jpa.entity")
                .persistenceUnit("aPersistenceUnit")
                .build();
    }

    @Primary
    @Bean(name = "aTransactionManager")
    public PlatformTransactionManager aTransactionManager(
            @Qualifier("aEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = "aMyBatisTransactionManager")
    public PlatformTransactionManager aMyBatisTransactionManager(
            @Qualifier("aDataSource") DataSource dataSource
    ) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = "aSqlSessionFactory")
    public SqlSessionFactory aSqlSessionFactory(
            @Qualifier("aDataSource") DataSource dataSource
    ) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setVfs(SpringBootVFS.class);
        factoryBean.setTypeAliasesPackage("com.sample.test.kfc.a.mybatis.dto");
        factoryBean.setMapperLocations(new PathMatchingResourcePatternResolver()
                .getResources("classpath*:mapper/a/**/*.xml"));
        return factoryBean.getObject();
    }

    @Bean(name = "aSqlSessionTemplate")
    public SqlSessionTemplate aSqlSessionTemplate(
            @Qualifier("aSqlSessionFactory") SqlSessionFactory sqlSessionFactory
    ) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
