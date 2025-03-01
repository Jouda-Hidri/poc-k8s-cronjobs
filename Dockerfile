FROM public.ecr.aws/docker/library/gradle:8.7.0-jdk21 as builder

USER gradle

COPY --chown=gradle:gradle . /tmp/
WORKDIR /tmp/

# Gradlew build
RUN ./gradlew clean build

FROM openjdk:21-jdk-slim
COPY --from=builder /tmp/build/libs/k8scronjobs-0.0.1.jar /home/nonroot/app.jar

ENTRYPOINT ["java","-jar","/home/nonroot/app.jar"]