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
 * b 모듈 전용 데이터베이스 설정입니다.
 *
 * <p>이 설정 클래스는 spring.datasource.b 값을 읽어 bDataSource를 만들고,
 * com.sample.test.kfc.b 하위의 JPA Entity/Repository와 MyBatis Mapper가
 * 모두 bDataSource만 사용하도록 연결합니다.</p>
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        // b 하위 업무 패키지가 추가되어도 JpaRepository 인터페이스를 재귀적으로 찾습니다.
        basePackages = "com.sample.test.kfc.b",
        entityManagerFactoryRef = "bEntityManagerFactory",
        transactionManagerRef = "bTransactionManager"
)
@MapperScan(
        // b 하위 전체를 보되 @Mapper가 붙은 인터페이스만 MyBatis Mapper로 등록합니다.
        basePackages = "com.sample.test.kfc.b",
        annotationClass = Mapper.class,
        sqlSessionFactoryRef = "bSqlSessionFactory",
        sqlSessionTemplateRef = "bSqlSessionTemplate"
)
public class BDatabaseConfig {

    @Bean(name = "bDataSourceProperties")
    @ConfigurationProperties(prefix = "spring.datasource.b")
    public DataSourceProperties bDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "bDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.b.hikari")
    public HikariDataSource bDataSource(
            @Qualifier("bDataSourceProperties") DataSourceProperties properties
    ) {
        return properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean(name = "bEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean bEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("bDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                // b 하위 업무 패키지의 @Entity 클래스를 재귀적으로 찾습니다.
                .packages("com.sample.test.kfc.b")
                .persistenceUnit("bPersistenceUnit")
                .build();
    }

    @Bean(name = "bTransactionManager")
    public PlatformTransactionManager bTransactionManager(
            @Qualifier("bEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = "bMyBatisTransactionManager")
    public PlatformTransactionManager bMyBatisTransactionManager(
            @Qualifier("bDataSource") DataSource dataSource
    ) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = "bSqlSessionFactory")
    public SqlSessionFactory bSqlSessionFactory(
            @Qualifier("bDataSource") DataSource dataSource
    ) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setVfs(SpringBootVFS.class);
        // mapper XML에서 dto 클래스명을 짧게 쓸 수 있도록 b 하위 DTO를 별칭으로 등록합니다.
        factoryBean.setTypeAliasesPackage("com.sample.test.kfc.b");
        factoryBean.setMapperLocations(new PathMatchingResourcePatternResolver()
                .getResources("classpath*:mapper/b/**/*.xml"));
        return factoryBean.getObject();
    }

    @Bean(name = "bSqlSessionTemplate")
    public SqlSessionTemplate bSqlSessionTemplate(
            @Qualifier("bSqlSessionFactory") SqlSessionFactory sqlSessionFactory
    ) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
