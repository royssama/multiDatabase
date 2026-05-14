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
 * a 모듈 전용 데이터베이스 설정입니다.
 *
 * <p>이 설정 클래스는 spring.datasource.a 값을 읽어 aDataSource를 만들고,
 * com.sample.test.kfc.a 하위의 JPA Entity/Repository와 MyBatis Mapper가
 * 모두 aDataSource만 사용하도록 연결합니다.</p>
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        // a 하위 업무 패키지가 추가되어도 JpaRepository 인터페이스를 재귀적으로 찾습니다.
        basePackages = "com.sample.test.kfc.a",
        entityManagerFactoryRef = "aEntityManagerFactory",
        transactionManagerRef = "aTransactionManager"
)
@MapperScan(
        // a 하위 전체를 보되 @Mapper가 붙은 인터페이스만 MyBatis Mapper로 등록합니다.
        basePackages = "com.sample.test.kfc.a",
        annotationClass = Mapper.class,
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
                // a 하위 업무 패키지의 @Entity 클래스를 재귀적으로 찾습니다.
                .packages("com.sample.test.kfc.a")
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
        // mapper XML에서 dto 클래스명을 짧게 쓸 수 있도록 a 하위 DTO를 별칭으로 등록합니다.
        factoryBean.setTypeAliasesPackage("com.sample.test.kfc.a");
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
