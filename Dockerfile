FROM tomcat:9-jdk17-openjdk-slim
RUN rm -rf /usr/local/tomcat/webapps/*
COPY ./src/main/webapp /usr/local/tomcat/webapps/ROOT
