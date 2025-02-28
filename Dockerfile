FROM public.ecr.aws/docker/library/gradle:8.7.0-jdk21 as builder

# Install libncurses5
USER root
RUN apt-get update && apt-get install -y libncurses5 && rm -rf /var/lib/apt/lists/*

USER gradle

# Arguments to auth with Artifactory
ARG artifactory_user
ARG artifactory_password

COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src

# Gradlew build
RUN ./gradlew clean shadowJar -Partifactory_user="$artifactory_user" -Partifactory_password="$artifactory_password" --no-daemon --stacktrace

FROM 660896697992.dkr.ecr.eu-central-1.amazonaws.com/sre-tools:java21-base
COPY --from=builder /home/gradle/src/service/build/libs/*.jar /home/nonroot/app.jar

ENV JAVA_TOOL_OPTIONS="\
    -XX:+PrintGCDetails \
    -XX:+HeapDumpOnOutOfMemoryError \
    -XX:+PrintFlagsFinal"

USER nonroot
ENTRYPOINT ["java","-jar","/home/nonroot/app.jar"]