# 멋사가계부

LIKELION CLD09 4팀 가계부 서비스

* 백엔드: Spring Boot 4 + JPA (`backend/`, 자세한 내용은 [backend/README.md](backend/README.md))
* 프론트엔드: React + Vite (`frontend/`, 자세한 내용은 [frontend/README.md](frontend/README.md))
* DB: MySQL 8.4

## Docker Compose로 실행하기

MySQL, 백엔드, 프론트엔드를 명령어 한 줄로 같이 실행하는 방법

### 구성

| 서비스 | 컨테이너 이름 | 포트 | 설명 |
| --- | --- | --- | --- |
| mysql | ledger-mysql | 외부 공개 안 함 | 처음 실행할 때 `backend/db/project_init.sql`로 테이블과 테스트 데이터 생성 |
| backend | ledger-backend | 8080 | `Dockerfile.backend`로 빌드, mysql이 healthy가 된 뒤에 시작 |
| frontend | ledger-frontend | 5500 → 80 | `Dockerfile.frontend`로 빌드, Nginx가 화면을 보여주고 `/api/` 요청은 backend로 전달 |

```
브라우저 ──5500──▶ frontend(Nginx) ──/api/──▶ backend:8080 ──▶ mysql:3306
```

| 파일 | 역할 |
| --- | --- |
| `docker-compose.yml` | 컨테이너 3개, 볼륨(`mysql-data`), 네트워크(`ledger-net`) 정의 |
| `Dockerfile.backend` | JDK 21로 jar 빌드 → JRE 21 이미지에서 실행 |
| `Dockerfile.frontend` | Node 24로 빌드 → Nginx 이미지에 결과물(`dist`) 복사 |
| `nginx-default.conf` | 화면 제공 + `/api/`를 `backend:8080`으로 프록시 |
| `.dockerignore` | `node_modules`, `build`, `.env` 등을 빌드에서 제외 |

### 의존성
* Docker Desktop (Windows/macOS) 또는 Docker Engine + Compose 플러그인 (Linux)
* JDK, Node, MySQL은 따로 설치하지 않아도 됨 (컨테이너 안에서 빌드/실행)

### 1. `.env` 만들기
레포 맨 위 (`docker-compose.yml`과 같은 위치)에 `.env` 파일을 만들고 값을 채움

```
MYSQL_DATABASE=ledger
MYSQL_USER=사용할_DB_사용자_이름
MYSQL_PASSWORD=사용할_DB_사용자_비밀번호
MYSQL_ROOT_PASSWORD=root_비밀번호
```

* `.env`에는 비밀번호가 들어가므로 **절대 커밋하지 않기**
* `backend/.env`(로컬 `bootRun`용)와는 다른 파일임
    * compose로 실행할 때는 `docker-compose.yml`이 위 `MYSQL_*` 값으로 backend의 `DATASOURCE_*` 값을 채워줌

### 2. 실행
레포 맨 위에서 실행

```
docker compose up -d --build
```

* 처음에는 이미지 빌드와 DB 초기화 때문에 몇 분 걸릴 수 있음
* 상태 확인: `docker compose ps`
    * mysql이 `healthy`, backend와 frontend가 `Up`이면 정상

### 3. 접속
* 화면: http://localhost:5500
* API: http://localhost:8080/api/payments

### 자주 쓰는 명령어

| 하고 싶은 것 | 명령어 |
| --- | --- |
| 로그 보기 | `docker compose logs -f backend` (mysql, frontend도 가능) |
| 코드 수정 후 다시 빌드 | `docker compose up -d --build` |
| 끄기 (DB 데이터는 유지) | `docker compose down` |
| 끄고 DB까지 초기화 | `docker compose down -v` |