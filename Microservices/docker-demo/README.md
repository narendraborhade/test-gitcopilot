docker build -t docker-demo:v1

docker image list

docker run -d -p 7000:7000 docker-demo:v1


docker file
FROM maven:3.8.6-openjdk-18-slim AS build
WORKDIR /home/app

COPY ./pom.xml /home/app/pom.xml
COPY ./src/main/java/com/example/docker_demo/DockerDemoApplication.java	/home/app/src/main/java/com/example/docker_demo/DockerDemoApplication.java

RUN mvn -f /home/app/pom.xml clean package

COPY . /home/app
RUN mvn -f /home/app/pom.xml clean package

FROM openjdk:18.0-slim
EXPOSE 9000
COPY --from=build /home/app/target/*.jar app.jar
ENTRYPOINT [ "sh", "-c", "java -jar /app.jar" ]