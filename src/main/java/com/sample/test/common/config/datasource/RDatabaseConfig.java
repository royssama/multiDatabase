package com.sample.test.common.config.datasource;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import org.apache.ibatis.annotations.Mapper;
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
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * kfc.r 모듈 전용 데이터베이스 설정입니다.
 *
 * <p>이 설정 클래스는 spring.datasource.r 값을 읽어 rDataSource를 만들고,
 * com.sample.test.kfc.r 하위의 JPA Entity/Repository와 MyBatis Mapper가
 * 모두 rDataSource만 사용하도록 연결합니다.</p>
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.sample.test.kfc.r",
        entityManagerFactoryRef = "rEntityManagerFactory",
        transactionManagerRef = "rTransactionManager"
)
@MapperScan(
        basePackages = "com.sample.test.kfc.r",
        annotationClass = Mapper.class,
        sqlSessionFactoryRef = "rSqlSessionFactory",
        sqlSessionTemplateRef = "rSqlSessionTemplate"
)
public class RDatabaseConfig {

    @Bean(name = "rDataSourceProperties")
    @ConfigurationProperties(prefix = "spring.datasource.r")
    public DataSourceProperties rDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "rDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.r.hikari")
    public HikariDataSource rDataSource(
            @Qualifier("rDataSourceProperties") DataSourceProperties properties
    ) {
        return properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean(name = "rEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean rEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("rDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .packages("com.sample.test.kfc.r")
                .persistenceUnit("rPersistenceUnit")
                .build();
    }

    @Bean(name = "rTransactionManager")
    public PlatformTransactionManager rTransactionManager(
            @Qualifier("rEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = "rMyBatisTransactionManager")
    public PlatformTransactionManager rMyBatisTransactionManager(
            @Qualifier("rDataSource") DataSource dataSource
    ) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = "rSqlSessionFactory")
    public SqlSessionFactory rSqlSessionFactory(
            @Qualifier("rDataSource") DataSource dataSource
    ) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setVfs(SpringBootVFS.class);
        factoryBean.setTypeAliasesPackage("com.sample.test.kfc.r");
        factoryBean.setMapperLocations(new PathMatchingResourcePatternResolver()
                .getResources("classpath*:mapper/r/**/*.xml"));
        return factoryBean.getObject();
    }

    @Bean(name = "rSqlSessionTemplate")
    public SqlSessionTemplate rSqlSessionTemplate(
            @Qualifier("rSqlSessionFactory") SqlSessionFactory sqlSessionFactory
    ) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
