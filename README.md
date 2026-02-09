# Spring Boot

what is spring boot?

Spring Boot is a framework for building application in the java programming language. It is a part of the spring framework. It make it easy to create stand-alone, production-grade spring based applications that you can just run.

The core frame work already reduce the boilerplate code and provide a lot of helpfull features for java application development.

However, Spring Boot takes this convenience to the next level by providing a set of tools and libraries that make it easy to build and deploy applications.



## Spring Boot Features
- Create stand-alone Spring applications
- Embed Tomcat, Jetty or Undertow directly (no need to deploy WAR files)
- Provide opinionated 'starter' dependencies to simplify your build configuration
- Automatically configure Spring and 3rd party libraries whenever possible
- Provide production-ready features such as metrics, health checks, and externalized configuration
- Absolutely no code generation and no requirement for XML configuration

## Spring Boot Starter

Spring Boot Starters are a set of convenient dependency descriptors that you can include in your application. You get a one-stop-shop for all the Spring and related technology that you need, without having to hunt through sample code and copy paste loads of dependency descriptors. For example, if you want to get started using Spring and JPA for database access, just include the spring-boot-starter-data-jpa dependency in your project, and you are good to go.

## Spring Boot Starter Parent

The spring-boot-starter-parent is a starter that provides a default configuration for a Spring Boot application. It is a parent POM that provides a default configuration for a Spring Boot application. It is a parent POM that provides a default configuration for a Spring Boot application.


Spring boot in  vs Code

view -> command palette -> spring initializr -> select maven -> select java version(4.0.2) -> java jar(21) ->create a new project -> select the dependencies(Spring Web) -> create the project -> open the project in vs code -> run the project -> open the browser and type http://localhost:8080/hello


then install maven in vs code
sudo apt update
sudo apt install maven


maven opencsv dependency
search in google maven opencsv -> maven repository -> select version -> copy the dependency and paste it in pom.xml file
<dependency>
    <groupId>com.opencsv</groupId>
    <artifactId>opencsv</artifactId>
    <version>5.7.1</version>
</dependency>

mvn validate -> will check the pom.xml file for any errors

mvn compile -> will compile the project
mvn test -> will run the test cases
mvn package -> will create a jar file in the target folder
cd target
java -jar myfirstproject-0.0.1-SNAPSHOT.jar
mvn install -> will install the jar file in the local repository
mvn clean -> will delete the target folder 

mvn package -> all thing will be done in one go


in pom.xml file  

parent means the parent of the project
use of parent is to provide a default configuration for the project

dependency management is used to manage the dependencies of the project

dependency is used to add the dependencies to the project

plugins is used to add the plugins to the project

build is used to configure the build process of the project

properties is used to define the properties of the project


IOC -> Inversion of Control

it work on the principle of dependency injection
which means that the control of the object creation is inverted from the developer to the framework

in spring boot we don't need to create the object of the class we just need to autowire it

DI -> Dependency Injection

@SpringBootApplication -> is a combination of three annotations

1.@Configuration -> is used to define the configuration of the project
2.@ComponentScan -> is used to scan the components of the project
3.@EnableAutoConfiguration -> is used to enable the auto configuration of the project


API -> Application programming interface

meaning of REST API -> Representational State Transfer API

it is a stateless protocol

it is a client server protocol

it is a cacheable protocol

it is a layered protocol

it is a uniform interface protocol

it is a code on demand protocol