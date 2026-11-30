## 프로젝트 빌드 방법 (현재)
### 윈도우 빌드
1. gradlew.bat clean build
    * JDK가 없으면 오라클 사이트에서 설치
2. mysql -u root database_name < project_init.sql
3. java -jar /build/libs/project1-0.0.1.jar
4. nginx 사이트에서 윈도우용 nginx 다운로드
5. cd c:\
   unzip nginx-1.31.10.zip
   cd nginx-1.31.10
   start nginx
6. 브라우저에서 Port 80으로 접속

### 리눅스 빌드
1. ./gradlew clean build
    * JDK가 없으면 sudo apt install openjdk-21-jdk, sudo dnf install java-21-openjdk
    * 다른 JDK 버전이 설치되어 있으면 sudo update-alternatives --config java, sudo update-alternatives --config javac로 JDK 21을 사용
        * JDK 17, JDK 25가 기본값으로 설정되면 Gradle에서 지원되지 않는 버전이라고 빌드를 거부함
2. mysql -u root database_name < project_init.sql
    * 정확히 mysql로 설치해야 함
    * Ubuntu는 mysql을 apt에서 지원하지만, Debian, Fedora는 mysql 패키지 자체가 MariaDB로 redirect되므로 Oracle 사이트에서 따로 설치해야 함
        * MariaDB를 써서 실행하려고 하면 JDBC Connector쪽에서 에러가 나서 실행되지 않음
3. java -jar /build/libs/project1-0.0.1.jar
4. sudo apt install nginx (Debian, Ubuntu), sudo dnf install nginx (Fedora, Rocky Linux)
5. 프런트엔드는 nginx 시스템이 시작되지 않으면 systemctl start nginx && systemctl enable nginx
    * 프런트엔드가 시작되지 않으면 journalctl -xeu systemctl로 에러 확인
6. 브라우저에서 Port 80으로 접속

### .env 설정
현재 테스트용이므로, 이후 Docker Compose 빌드에서는 SQL 테이블 생성부터 다시 수정 예정
SPRING_DATASOURCE_URL=(MySQL 데이터베이스 URL, 대부분 localhost이지만 )
SPRING_DATASOURCE_PORT=3306(MySQL 포트, MySQL 포트를 바꾸면 그 포트로 바꿔야 함)
SPRING_DATASOURCE_DB=lion_wallet
SPRING_DATASOURCE_USERNAME=project1
SPRING_DATASOURCE_PASSWORD=password

## 프로젝트 빌드 방법 (완료) - 별도 feature로 지정
1. docker compose up -d로 한번에 실행
2. 브라우저에서 Port 80으로 접속