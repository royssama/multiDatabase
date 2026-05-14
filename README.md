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
│   │   ├── CommonDatabaseConfig.java   ← spring.datasource.common (JPA + MyBatis)
│   │   ├── DDatabaseConfig.java
│   │   └── RDatabaseConfig.java
│   ├── monitoring                        ← common 전용 업무 (JPA + MyBatis CRUD 예제)
│   │   ├── api
│   │   ├── domain
│   │   ├── dto
│   │   ├── mapper
│   │   ├── repository
│   │   └── service
│   └── swagger/OpenApiConfig.java
└── kfc
    ├── KfcApplication.java
    ├── d          ← spring.datasource.d 가 바인딩되는 업무 루트
    │   └── tr
    │       └── tra
    │           ├── api
    │           ├── domain
    │           ├── dto
    │           ├── mapper
    │           ├── repository
    │           └── service
    └── r          ← spring.datasource.r 가 바인딩되는 업무 루트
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
├── db
│   ├── oracle-common-datasource.sql    ← common 스키마용 DDL
│   ├── oracle-d-datasource.sql
│   └── oracle-r-datasource.sql
└── mapper
    ├── common/MonitoringOrderMapper.xml   ← common 데이터소스용 MyBatis XML
    ├── d/tr/tra/DTraOrderMapper.xml
    └── r/tr/trb/RTrbOrderMapper.xml
```

업무 패키지는 `모듈명.2레벨.3레벨` 형태로 구성합니다.

- **d** 데이터소스(주 `@Primary`): 패키지 `com.sample.test.kfc.d` — 예: `com.sample.test.kfc.d.tr.tra`
- **r** 데이터소스: 패키지 `com.sample.test.kfc.r` — 예: `com.sample.test.kfc.r.tr.trb`
- **common** 데이터소스: 패키지 `com.sample.test.common` — 예: `com.sample.test.common.monitoring` (JPA·MyBatis 모두 `spring.datasource.common`만 사용)

(패키지 디렉터리는 `kfc.d` / `kfc.r`, HTTP API 베이스 경로는 `/api/d/...` / `/api/r/...`, `application.yml` 데이터소스 키는 `d` / `r`입니다. 공통 모듈은 `/api/common/monitoring` 및 키 `common`입니다.)

각 업무 패키지 하위에는 `api`, `domain`, `dto`, `mapper`, `repository`, `service`를 둡니다.
JPA와 MyBatis를 별도 최상위 폴더로 나누지 않고, 하나의 업무 패키지 안에서 같이 사용합니다.

## 데이터소스 분리

`application.yml`의 `spring.datasource.d`는 패키지 `com.sample.test.kfc.d`에서만 사용합니다.

```yaml
spring:
  datasource:
    d:
      driver-class-name: oracle.jdbc.OracleDriver
      url: jdbc:oracle:thin:@//localhost:1521/KFCDEV
      username: test01
      password: test01
```

`application.yml`의 `spring.datasource.r`은 패키지 `com.sample.test.kfc.r`에서만 사용합니다.

```yaml
spring:
  datasource:
    r:
      driver-class-name: oracle.jdbc.OracleDriver
      url: jdbc:oracle:thin:@//localhost:1521/KFCDEV
      username: test02
      password: test02
```

`spring.datasource.common`은 **`com.sample.test.common` 이하**(예: `monitoring`)의 JPA·MyBatis가 사용합니다. `mapper/common/**/*.xml` 만 이 데이터소스의 `SqlSessionFactory`에 로드됩니다.

```yaml
spring:
  datasource:
    common:
      driver-class-name: oracle.jdbc.OracleDriver
      url: jdbc:oracle:thin:@//localhost:1521/KFCDEV
      username: test03
      password: test03
```

`spring.datasource.d`와 `spring.datasource.r`에 **서로 다른 Oracle 사용자**(예: `phy182` / `phy183`)를 쓰면, JPA·MyBatis가 보는 테이블(`D_KFC_*`, `R_KFC_*`)도 **스키마가 완전히 분리**됩니다. `d` 쪽에서 `ORDER_ID=1`을 만들었다고 해서 `r` 쪽 `PUT /api/r/.../mybatis/orders/1`에 같은 행이 생기지는 않습니다. `r` API로 주문을 다루려면 **r에 연결된 사용자 스키마**에 `R_KFC_ORDER` DDL을 실행한 뒤, `POST /api/r/.../mybatis/orders`로 생성하거나 동일 ID 행을 직접 넣어야 합니다. **`common`** 은 별도 풀·스키마이므로 `C_KFC_*` 테이블은 **`spring.datasource.common`에 연결된 사용자**에 생성해야 합니다.

## 예제 API

| 데이터소스 | 업무 패키지 | 기술 | 경로 |
| --- | --- | --- | --- |
| d | `kfc.d` | JPA | `/api/d/tr/tra/jpa/menus` |
| d | `kfc.d` | MyBatis | `/api/d/tr/tra/mybatis/orders` |
| r | `kfc.r` | JPA | `/api/r/tr/trb/jpa/menus` |
| r | `kfc.r` | MyBatis | `/api/r/tr/trb/mybatis/orders` |
| common | `common.monitoring` | JPA | `/api/common/monitoring/jpa/menus` |
| common | `common.monitoring` | MyBatis | `/api/common/monitoring/mybatis/orders` |

Swagger UI는 `/swagger-ui.html`에서 확인할 수 있습니다.

## MapperScan 방식

`DDatabaseConfig`, `RDatabaseConfig`는 각각 `com.sample.test.kfc.d`, `com.sample.test.kfc.r`
패키지 전체를 JPA·MyBatis로 스캔합니다. **`CommonDatabaseConfig`** 는 `spring.datasource.common` 으로
`com.sample.test.common` 패키지 전체를 JPA(`@EnableJpaRepositories`)·MyBatis(`@MapperScan`)로 스캔하고,
MyBatis XML 위치는 **`classpath*:mapper/common/**/*.xml`** 입니다. (`KfcApplication`에는 `@MapperScan`이 없습니다.)

`DDatabaseConfig` (데이터소스 **d**):

```java
@MapperScan(
    basePackages = "com.sample.test.kfc.d",
    annotationClass = Mapper.class,
    sqlSessionFactoryRef = "dSqlSessionFactory",
    sqlSessionTemplateRef = "dSqlSessionTemplate"
)
```

`RDatabaseConfig` (데이터소스 **r**):

```java
@MapperScan(
    basePackages = "com.sample.test.kfc.r",
    annotationClass = Mapper.class,
    sqlSessionFactoryRef = "rSqlSessionFactory",
    sqlSessionTemplateRef = "rSqlSessionTemplate"
)
```

`CommonDatabaseConfig` (데이터소스 **common**):

```java
@EnableJpaRepositories(
    basePackages = "com.sample.test.common",
    entityManagerFactoryRef = "commonEntityManagerFactory",
    transactionManagerRef = "commonTransactionManager"
)
@MapperScan(
    basePackages = "com.sample.test.common",
    annotationClass = Mapper.class,
    sqlSessionFactoryRef = "commonSqlSessionFactory",
    sqlSessionTemplateRef = "commonSqlSessionTemplate"
)
```

따라서 `kfc.d`·`kfc.r`·`common` 아래에 `*.mapper` 패키지가 늘어나도
설정 클래스에 패키지를 일일이 추가할 필요가 없습니다.
단, MyBatis mapper 인터페이스에는 `@Mapper`를 붙여야 합니다.

## 예제 테이블

**ORA-02289(시퀀스가 존재하지 않습니다)** 는 해당 Oracle 사용자 스키마에 `SEQ_D_KFC_*` / `SEQ_R_KFC_*` / `SEQ_C_KFC_*` 가 없을 때 납니다.  
`spring.datasource.d` 사용자로는 `src/main/resources/db/oracle-d-datasource.sql`, `spring.datasource.r` 사용자로는 `oracle-r-datasource.sql`, **`spring.datasource.common` 사용자**로는 **`oracle-common-datasource.sql`** 을 실행하세요(계정이 다르면 **각 사용자 스키마**에 맞는 스크립트를 실행).

스키마에 아래 객체를 만든 뒤, 연결 사용자(예: `PHY182`)에 맞게 실행하세요.  
테이블·시퀀스 접두어 `D_` / `R_` / **`C_`** 는 각각 **데이터소스 `d` / `r` / `common`** 및 패키지 `kfc.d` / `kfc.r` / **`common`** 과 맞춰 두었습니다.
이전에 `A_KFC_*` / `B_KFC_*` 로 만들었다면 동일 스키마에서 위 DDL로 재생성하거나, Oracle `RENAME` / 데이터 이전 후 기존 객체를 정리하세요.

### common 데이터소스 (`common.monitoring`) — JPA 메뉴

```sql
CREATE SEQUENCE SEQ_C_KFC_MENU START WITH 1 INCREMENT BY 1;
CREATE TABLE C_KFC_MENU (
    MENU_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    PRICE NUMBER NOT NULL,
    DESCRIPTION VARCHAR2(500)
);
```

### common 데이터소스 — MyBatis 주문

```sql
CREATE SEQUENCE SEQ_C_KFC_ORDER START WITH 1 INCREMENT BY 1;
CREATE TABLE C_KFC_ORDER (
    ORDER_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    QUANTITY NUMBER NOT NULL,
    ORDER_STATUS VARCHAR2(30) NOT NULL
);
```

위 `common`용 DDL은 한 파일로 묶인 **`src/main/resources/db/oracle-common-datasource.sql`** 에도 동일하게 들어 있습니다.

### d 데이터소스 (`kfc.d`) — JPA 메뉴

```sql
CREATE SEQUENCE SEQ_D_KFC_MENU START WITH 1 INCREMENT BY 1;
CREATE TABLE D_KFC_MENU (
    MENU_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    PRICE NUMBER NOT NULL,
    DESCRIPTION VARCHAR2(500)
);
```

### r 데이터소스 (`kfc.r`) — JPA 메뉴

```sql
CREATE SEQUENCE SEQ_R_KFC_MENU START WITH 1 INCREMENT BY 1;
CREATE TABLE R_KFC_MENU (
    MENU_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    PRICE NUMBER NOT NULL,
    DESCRIPTION VARCHAR2(500)
);
```

### d 데이터소스 (`kfc.d`) — MyBatis 주문

```sql
CREATE SEQUENCE SEQ_D_KFC_ORDER START WITH 1 INCREMENT BY 1;
CREATE TABLE D_KFC_ORDER (
    ORDER_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    QUANTITY NUMBER NOT NULL,
    ORDER_STATUS VARCHAR2(30) NOT NULL
);
```

### r 데이터소스 (`kfc.r`) — MyBatis 주문

```sql
CREATE SEQUENCE SEQ_R_KFC_ORDER START WITH 1 INCREMENT BY 1;
CREATE TABLE R_KFC_ORDER (
    ORDER_ID NUMBER PRIMARY KEY,
    MENU_NAME VARCHAR2(100) NOT NULL,
    QUANTITY NUMBER NOT NULL,
    ORDER_STATUS VARCHAR2(30) NOT NULL
);
```
