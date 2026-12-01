## 프로젝트 빌드 방법
### 의존성
* JDK 21
    * 윈도우 환경에서는 JDK가 없으면 오라클 사이트에서 설치
    * 리눅스 환경에서는 JDK가 없으면 sudo apt install openjdk-21-jdk, sudo dnf install java-21-openjdk
    * 리눅스 환경에서 다른 JDK 버전이 설치되어 있으면 sudo update-alternatives --config java, sudo update-alternatives --config javac로 JDK 21을 사용
        * JDK 17, JDK 25가 기본값으로 설정되면 Gradle에서 지원되지 않는 버전이라고 빌드를 거부함
* MySQL 8.4
    * 정확히 mysql로 설치해야 함
        * 리눅스 환경의 경우 Ubuntu는 mysql을 apt에서 지원하지만, Debian, Fedora는 mysql 패키지 자체가 MariaDB로 redirect되므로 Oracle 사이트에서 따로 설치해야 함
        * MariaDB를 써서 실행하려고 하면 JDBC Connector쪽에서 에러가 나서 실행되지 않음

### 윈도우 빌드
1. ./gradlew.bat clean build
2. project_init.sql 복사 후 mysql shell에 붙여넣기
3. java -jar /build/libs/project1-0.0.1.jar
* bash쉘 사용
```
./gradlew.bat clean build
mysql -u root < db/project_init.sql
gradle bootRun
```


### 리눅스 빌드
1. ./gradlew clean build
2. project_init.sql 복사 후 mysql shell에 붙여넣기
3. gradle bootRun
* bash쉘 사용
```
./gradlew clean build
mysql -u root < db/project_init.sql
java -jar build/libs/project1-0.0.1.jar trace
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