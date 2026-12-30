# Test image for the Jenkinsfile: Java, Maven and Chromium.
# Keep the version equal to selenium.version in pom.xml.
FROM maven:3-eclipse-temurin-25 AS maven

FROM selenium/standalone-chromium:4.55.0
COPY --from=maven /opt/java/openjdk /opt/java/openjdk
COPY --from=maven /usr/share/maven /usr/share/maven
ENV JAVA_HOME=/opt/java/openjdk PATH=/opt/java/openjdk/bin:/usr/share/maven/bin:$PATH
