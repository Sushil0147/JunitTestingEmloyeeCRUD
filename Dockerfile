FROM openjdk:23-jdk

ADD target/employee-rest-api.jar employee-rest-api.jar

ENTRYPOINT ["java","-jar","/employee-rest-api.jar"]