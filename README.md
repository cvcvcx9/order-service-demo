# Order Service Demo (Spring Transaction Lab)

간단한 주문/재고 도메인으로 **스프링 트랜잭션, 더티체킹, 검증/예외, 문서화, 배포**까지 실무 흐름을 한 번에 보여주는 데모.

![Java](https://img.shields.io/badge/Java-17+-blue)
![SpringBoot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Build](https://img.shields.io/github/actions/workflow/status/USER/order-service-demo/ci.yml?label=CI)
![License](https://img.shields.io/badge/license-MIT-lightgrey)

## 핵심 포인트
- @Transactional 기반 **더티체킹/롤백** 시연 (Day1)
- 표준화된 **에러 응답/검증** 필터 (Day2 예정)
- Swagger(OpenAPI)로 **API 문서 자동화**
- Testcontainers/H2 기반 **실전형 테스트**
- Docker Compose로 **로컬 1커맨드 실행**
- GitHub Actions **CI 파이프라인**

## 빠른 실행
# 1) 로컬 H2(dev) 프로필
```bash
./gradlew bootRun
```

# 2) Docker로 app+MySQL
```bash
docker compose -f docker/docker-compose.yml up -d
```
Swagger UI: http://localhost:8080/swagger-ui.html

H2 console(dev): http://localhost:8080/h2-console (jdbc:h2:mem:testdb)

API 퀵스타트 (curl)
```bash
# 상품 생성(예: 컨트롤러 준비 시)
curl -X POST 'http://localhost:8080/products' \
  -H 'Content-Type: application/json' \
  -d '{"name":"cvcvcx","stock":10}'

# 주문 → 재고 감소
curl -X POST 'http://localhost:8080/orders?productId=1&qty=3'
```

P6Spy 로그로 실제 UPDATE SQL/바인딩 파라미터 확인
캡처: /docs/screenshots/tx-rollback.png

기술 스택
Spring Boot, Spring Data JPA, Validation, Springdoc/OpenAPI

H2/Testcontainers(MySQL), Lombok, P6Spy

Docker, Docker Compose

GitHub Actions

향후 계획(Roadmap)
 Day2: DTO/Entity 분리, Validation, 글로벌 예외 처리

 Day3: JPA 성능(N+1, fetch join, batch-size), Querydsl

 Day4: 통합 테스트 + Testcontainers

 Day5: Security/JWT

 Day6: 캐시(Redis)

 Day7: 문서화/배포(도커)