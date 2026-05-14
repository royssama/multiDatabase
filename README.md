# multiDatabase

Spring Boot 3.2.5 + Gradle 기반의 멀티 데이터베이스 예제 프로젝트입니다.

## 사용 기술

- Spring Boot 3.2.5
- Gradle
- Lombok
- Oracle JDBC(ojdbc8)
- Jasypt Spring Boot Starter 3.0.5
- MyBatis Spring Boot Starter 3.0.5
- Spring Data JPA
- Swagger UI(Springdoc OpenAPI)

## 패키지 구조

```text
src/main/java/com/sample/test
├── common
│   ├── config/datasource
│   │   ├── ADatabaseConfig.java
│   │   └── BDatabaseConfig.java
│   └── swagger/OpenApiConfig.java
└── kfc
    ├── KfcApplication.java
    ├── a
    │   └── tr
    │       └── tra
    │           ├── api
    │           ├── domain
    │           ├── dto
    │           ├── mapper
    │           ├── repository
    │           └── service
    └── b
        └── tr
            └── trb
                ├── api
                ├── domain
                ├── dto
                ├── mapper
                ├── repository
                └── service

src/main/resources
├── application.yml
└── mapper
    ├── a/tr/tra/ATraOrderMapper.xml
    └── b/tr/trb/BTrbOrderMapper.xml
```

업무 패키지는 `모듈명.2레벨.3레벨` 형태로 구성합니다.

- a 모듈 예: `com.sample.test.kfc.a.tr.tra`
- b 모듈 예: `com.sample.test.kfc.b.tr.trb`

각 업무 패키지 하위에는 `api`, `domain`, `dto`, `mapper`, `repository`, `service`를 둡니다.
JPA와 MyBatis를 별도 최상위 폴더로 나누지 않고, 하나의 업무 패키지 안에서 같이 사용합니다.

## 데이터소스 분리

`application.yml`의 `spring.datasource.a`는 `com.sample.test.kfc.a` 모듈에서만 사용합니다.

```yaml
spring:
  datasource:
    a:
      driver-class-name: oracle.jdbc.OracleDriver
      url: jdbc:oracle:thin:@//localhost:1521/KFCDEV
      username: test01
      password: test01
```

`application.yml`의 `spring.datasource.b`는 `com.sample.test.kfc.b` 모듈에서만 사용합니다.

```yaml
spring:
  datasource:
    b:
      driver-class-name: oracle.jdbc.OracleDriver
      url: jdbc:oracle:thin:@//localhost:1521/KFCDEV
      username: test02
      password: test02
```

## 예제 API

| 모듈 | 기술 | 경로 |
| --- | --- | --- |
| a | JPA | `/api/a/tr/tra/jpa/menus` |
| a | MyBatis | `/api/a/tr/tra/mybatis/orders` |
| b | JPA | `/api/b/tr/trb/jpa/menus` |
| b | MyBatis | `/api/b/tr/trb/mybatis/orders` |

Swagger UI는 `/swagger-ui.html`에서 확인할 수 있습니다.

## MapperScan 방식

`ADatabaseConfig`, `BDatabaseConfig`는 `com.sample.test.kfc.a`, `com.sample.test.kfc.b`
모듈 전체를 스캔합니다.

```java
@MapperScan(
    basePackages = "com.sample.test.kfc.a",
    annotationClass = Mapper.class,
    sqlSessionFactoryRef = "aSqlSessionFactory",
    sqlSessionTemplateRef = "aSqlSessionTemplate"
)
```

따라서 `a.tr.tra.mapper`, `a.xx.xxx.mapper` 같은 업무 패키지가 추가되어도
설정 파일에 mapper 패키지를 매번 추가할 필요가 없습니다.
단, MyBatis mapper 인터페이스에는 `@Mapper`를 붙여야 합니다.

## 예제 테이블

JPA 예제는 메뉴 테이블을 사용합니다.

```sql
CREATE SEQUENCE SEQ_A_KFC_MENU START WITH 1 INCREMENT BY 1;
CREATE TABLE A_KFC_MENU (
    MENU_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    PRICE NUMBER NOT NULL,
    DESCRIPTION VARCHAR2(500)
);

CREATE SEQUENCE SEQ_B_KFC_MENU START WITH 1 INCREMENT BY 1;
CREATE TABLE B_KFC_MENU (
    MENU_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    PRICE NUMBER NOT NULL,
    DESCRIPTION VARCHAR2(500)
);
```

MyBatis 예제는 주문 테이블을 사용합니다.

```sql
CREATE SEQUENCE SEQ_A_KFC_ORDER START WITH 1 INCREMENT BY 1;
CREATE TABLE A_KFC_ORDER (
    ORDER_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    QUANTITY NUMBER NOT NULL,
    ORDER_STATUS VARCHAR2(30) NOT NULL
);

CREATE SEQUENCE SEQ_B_KFC_ORDER START WITH 1 INCREMENT BY 1;
CREATE TABLE B_KFC_ORDER (
    ORDER_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    QUANTITY NUMBER NOT NULL,
    ORDER_STATUS VARCHAR2(30) NOT NULL
);
```
