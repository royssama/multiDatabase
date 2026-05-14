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
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * kfc.d 모듈 전용 데이터베이스 설정입니다.
 *
 * <p>이 설정 클래스는 spring.datasource.d 값을 읽어 dDataSource를 만들고,
 * com.sample.test.kfc.d 하위의 JPA Entity/Repository와 MyBatis Mapper가
 * 모두 dDataSource만 사용하도록 연결합니다.</p>
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.sample.test.kfc.d",
        entityManagerFactoryRef = "dEntityManagerFactory",
        transactionManagerRef = "dTransactionManager"
)
@MapperScan(
        basePackages = "com.sample.test.kfc.d",
        annotationClass = Mapper.class,
        sqlSessionFactoryRef = "dSqlSessionFactory",
        sqlSessionTemplateRef = "dSqlSessionTemplate"
)
public class DDatabaseConfig {

    @Primary
    @Bean(name = "dDataSourceProperties")
    @ConfigurationProperties(prefix = "spring.datasource.d")
    public DataSourceProperties dDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean(name = "dDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.d.hikari")
    public HikariDataSource dDataSource(
            @Qualifier("dDataSourceProperties") DataSourceProperties properties
    ) {
        return properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Primary
    @Bean(name = "dEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean dEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("dDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .packages("com.sample.test.kfc.d")
                .persistenceUnit("dPersistenceUnit")
                .build();
    }

    @Primary
    @Bean(name = "dTransactionManager")
    public PlatformTransactionManager dTransactionManager(
            @Qualifier("dEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = "dMyBatisTransactionManager")
    public PlatformTransactionManager dMyBatisTransactionManager(
            @Qualifier("dDataSource") DataSource dataSource
    ) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = "dSqlSessionFactory")
    public SqlSessionFactory dSqlSessionFactory(
            @Qualifier("dDataSource") DataSource dataSource
    ) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setVfs(SpringBootVFS.class);
        factoryBean.setTypeAliasesPackage("com.sample.test.kfc.d");
        factoryBean.setMapperLocations(new PathMatchingResourcePatternResolver()
                .getResources("classpath*:mapper/d/**/*.xml"));
        return factoryBean.getObject();
    }

    @Bean(name = "dSqlSessionTemplate")
    public SqlSessionTemplate dSqlSessionTemplate(
            @Qualifier("dSqlSessionFactory") SqlSessionFactory sqlSessionFactory
    ) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
