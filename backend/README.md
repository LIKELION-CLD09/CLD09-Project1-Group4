## 프로젝트 빌드 방법
### 의존성
* JDK 21
* MySQL 8.4

### 윈도우 빌드
* bash쉘 사용
* database_name은 본인 DB 이름으로 (없으면 CREATE DATABASE IF NOT EXISTS database_name)
```
./gradlew.bat clean build
mysql -u root < db/project_init.sql
./gradlew.bat bootRun
```


### 리눅스 빌드
* bash쉘 사용
* database_name은 본인 DB 이름으로 (없으면 CREATE DATABASE IF NOT EXISTS database_name)
```
chmod +x gradlew
./gradlew clean build
sudo mysql -u root database_name < db/project_init.sql
./gradlew bootRun
```

### .env 설정
* .env.example에서 바꿔야 하는 값
    * SPRING_DATASOURCE_DB: 본인 DB 이름
    * SPRING_DATASOURCE_USERNAME: 본인 mysql 사용자 이름
    * SPRING_DATASOURCE_PASSWORD: 본인 mysql 사용자 비밀번호
    * SPRING_DATASOURCE_DDL: 개발 중엔 update (테이블 자동 생성/변경)
    * SPRING_DOCKER_COMPOSE_ENABLED: 개발 중엔 false (아니면 gradle bootRun에서 docker compose가 실행되서 에러가 나옴)

### 배포
1. GitHub 프로젝트 페이지의 `Actions` 탭으로 이동
2. 좌측 사이드바에서 `Manual deployment BE` 워크플로 선택
3. 우상단 `Run workflow` 클릭 -> `dev` 브랜치 선택 -> 하위 `Run workflow` 클릭
