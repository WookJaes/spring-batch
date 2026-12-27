# 주문 정산 배치

Spring Batch로 지정한 날짜의 주문을 조회하고, 주문 금액에서 수수료 3%를 차감한 뒤 주문별 정산 내역을 저장하는 실습 프로젝트입니다.

## 기술 스택

- Java 21, Gradle
- Spring Boot 4.2.1, Spring Batch, Spring Data JPA
- MySQL 8.4, Docker Compose

## 배치 처리 흐름

| 단계 | 처리 내용 |
|---|---|
| Reader | `orders`에서 주문일이 `targetDate`와 일치하는 주문을 ID 순으로 1,000건씩 조회 |
| Processor | 주문 금액의 3%를 수수료로 계산해 소수점 이하를 버리고 주문 금액에서 차감 |
| Writer | 주문 번호, 가맹점명, 정산금액, 정산 처리일을 `settlement`에 저장 |

배치는 1,000건 단위로 처리하며, 실행이 끝나면 상태와 소요 시간을 로그에 기록하고 종료합니다.

## 실행 방법

### 1. 환경 설정

```bash
git clone https://github.com/WookJaes/spring-batch.git
cd spring-batch
cp .env.example .env
```

`.env`의 `DB_PASSWORD`에 로컬 MySQL에서 사용할 비밀번호를 입력합니다.

### 2. MySQL 실행

```bash
docker compose up -d mysql
```

MySQL은 `127.0.0.1:3306`에서 실행되며, 최초 실행 시 `batch_db`가 생성됩니다.

### 3. 정산 배치 실행

`targetDate`에 정산 대상 주문일을 `YYYY-MM-DD` 형식으로 지정합니다.

```bash
./gradlew bootRun --args='targetDate=2025-01-21'
```

### 4. 정산 결과 확인

`batch_db`에서 아래 SQL을 실행해 주문 금액과 정산금액을 비교합니다.

```sql
SELECT o.id AS order_id,
       o.store_name,
       o.amount AS order_amount,
       s.settlement_amount,
       s.settlement_date
FROM orders o
LEFT JOIN settlement s ON s.order_id = o.id
WHERE o.order_date = '2025-01-21'
ORDER BY o.id;
```
