## 프로젝트 빌드 방법
### 의존성
* JDK 21
* MySQL 8.4

### 윈도우 빌드
* bash쉘 사용
```
./gradlew.bat clean build
mysql -u root < db/project_init.sql
./gradlew.bat bootRun
```


### 리눅스 빌드
* bash쉘 사용
```
chmod +x gradlew
./gradlew clean build
mysql -u root < db/project_init.sql
./gradlew bootRun
```

### .env 설정
* SPRING_DATASOURCE_DDL: 개발 중엔 update (테이블 자동 생성/변경)
* SPRING_DOCKER_COMPOSE_ENABLED: 개발 중엔 false (아니면 gradle bootRun에서 docker compose가 실행되서 에러가 나옴)
```
SPRING_DATASOURCE_URL=localhost
SPRING_DATASOURCE_PORT=3306
SPRING_DATASOURCE_DB=lion_wallet
SPRING_DATASOURCE_USERNAME=project1
SPRING_DATASOURCE_PASSWORD=password
SPRING_DATASOURCE_DDL=validate
SPRING_DOCKER_COMPOSE_ENABLED=false
```
