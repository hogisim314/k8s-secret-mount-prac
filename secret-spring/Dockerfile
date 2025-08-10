# 1. 베이스 이미지로 OpenJDK를 사용
FROM openjdk:17-jdk-slim

# 2. 작업 디렉토리 생성
WORKDIR /app

# 3. 빌드한 JAR 파일을 Docker 이미지에 복사
COPY build/libs/secret-spring-0.0.1-SNAPSHOT.jar /app/secret-spring.jar

# 4. JAR 파일 실행
ENTRYPOINT ["java", "-jar", "secret-spring.jar"]

# 5. 컨테이너가 사용할 포트 노출 (Spring Boot의 기본 포트는 8080)
EXPOSE 8080
