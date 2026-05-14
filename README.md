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
    │   ├── jpa
    │   └── mybatis
    └── b
        ├── jpa
        └── mybatis

src/main/resources
├── application.yml
└── mapper
    ├── a/AKfcOrderMapper.xml
    └── b/BKfcOrderMapper.xml
```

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
| a | JPA | `/api/a/jpa/menus` |
| a | MyBatis | `/api/a/mybatis/orders` |
| b | JPA | `/api/b/jpa/menus` |
| b | MyBatis | `/api/b/mybatis/orders` |

Swagger UI는 `/swagger-ui.html`에서 확인할 수 있습니다.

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
