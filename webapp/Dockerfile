
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY webapp/pom.xml .
RUN mvn -B dependency:go-offline

COPY webapp/src ./src
RUN mvn -B clean package -DskipTests

FROM tomcat:10.1-jre21-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY --from=build /app/target/WebApp-1.0.0.war /usr/local/tomcat/webapps/ROOT.war

COPY THIRD-PARTY-NOTICES.md /usr/local/tomcat/THIRD-PARTY-NOTICES.md
COPY third-party-sources/mysql-connector-j-26.10.0.zip /usr/local/tomcat/mysql-connector-j-26.10.0-source.zip

EXPOSE 8080

CMD ["catalina.sh", "run"]
