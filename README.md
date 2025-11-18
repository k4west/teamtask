# TeamTask Monorepo

루트에는 `backend`(Spring Boot + MyBatis)와 `frontend`(React + Vite) 디렉터리가 있으며, 별도의 Git 저장소를 초기화하지 않았습니다. 루트 저장소 하나로 두 프로젝트를 관리합니다.

## Backend (Spring Boot)
- 빌드 도구: Maven
- 기본 패키지: `com.scsa.ep`
- 주요 의존성: Spring Boot Web, MyBatis, Oracle JDBC 드라이버, Lombok
- MyBatis 매퍼와 엔티티/DTO, 서비스, 컨트롤러 뼈대가 포함되어 있습니다.

### 실행 방법
1. Java 17 이상을 준비합니다.
2. `backend` 디렉터리에서 아래 명령으로 애플리케이션을 실행합니다.
   ```bash
   ./mvnw spring-boot:run # Maven Wrapper 추가 전이라면 `mvn spring-boot:run`
   ```

### 환경 변수 (Oracle 연결 정보)
`backend/src/main/resources/application.yml`에서 아래 값을 기본 제공하며, 필요시 환경 변수로 덮어쓸 수 있습니다.
- `ORACLE_HOST` (기본: `localhost`)
- `ORACLE_PORT` (기본: `1521`)
- `ORACLE_SERVICE_NAME` (기본: `XE`)
- `ORACLE_USERNAME` / `ORACLE_PASSWORD` (기본: `teamtask`)

### 의존성 관리
- `backend/pom.xml`에서 Maven 중앙 저장소와 MyBatis 스타터, Oracle JDBC, Lombok을 관리합니다.

## Frontend (React + Vite)
- 라우팅: `react-router-dom`
- 공통 레이아웃과 헤더, 기본 페이지(Home, Users, Classes, Tasks) 스켈레톤 포함
- API 클라이언트: `axios` (`src/api/client.js`)

### 실행 방법
1. Node.js 18 이상을 준비합니다.
2. 의존성 설치 및 개발 서버 실행
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

### 환경 변수
- `VITE_API_BASE_URL`: 백엔드 API 베이스 URL (기본값: `http://localhost:8080/api`)

### 의존성 관리
- `frontend/package.json`에서 React, Vite, axios 등의 버전을 관리합니다. Vite 설정은 `frontend/vite.config.js`에 있습니다.

## 프로젝트 구조
- `backend`: Spring Boot 애플리케이션, MyBatis 매퍼 XML 포함
- `frontend`: React/Vite UI 스켈레톤
- `.gitignore`: Java/Maven/Node 빌드 아티팩트 제외

