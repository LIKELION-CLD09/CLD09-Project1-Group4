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
* .env에서 설정하기 전 DB와 해당 DB를 조작할 수 있는 권한이 있는 normal user가 있어야 함
* .env.example에서 바꿔야 하는 값
    * DATASOURCE_DB: 본인 DB 이름
    * DATASOURCE_URL: DB URL
    * DATASOURCE_PORT: mysql port (기본 3306)
    * DATASOURCE_USERNAME: 본인 mysql 사용자 이름
    * DATASOURCE_PASSWORD: 본인 mysql 사용자 비밀번호
    * DATASOURCE_DDL: 개발 중엔 update (테이블 자동 생성/변경)
    * DOCKER_COMPOSE_ENABLED: 개발 중엔 false (아니면 gradle bootRun에서 docker compose가 실행되서 에러가 나옴)
