FROM eclipse-temurin:17-jre AS builder
WORKDIR /builder
ADD ./target/*.jar app.jar
RUN java -Djarmode=tools -jar app.jar extract --layers --destination extracted

#https://docs.spring.io/spring-boot/reference/packaging/container-images/dockerfiles.html
FROM eclipse-temurin:17-jre
WORKDIR /application

COPY --from=builder /builder/extracted/dependencies/ ./
COPY --from=builder /builder/extracted/spring-boot-loader ./
COPY --from=builder /builder/extracted/snapshot-dependencies ./
COPY --from=builder /builder/extracted/application/ ./

ENTRYPOINT ["java", "-jar", "app.jar"]