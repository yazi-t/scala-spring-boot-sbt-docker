# Scala, Spring Boot, SBT, Docker, MySQL sample application

This application is a demonstration of using Scala language to write a Spring Boot web application which built with SBT.
The application is containerized with Docker and connected to a MySQL Docker database container.
The example covers up end-to-end steps of building an application.

## Tech stack
### Scala
Used to write application layers - controller, service, dao and entity. Compiled into class files and executed in JVM platform.

### JVM
The runtime used to execute the application. The application is expected to run on JDK 22 and tested with JDK 24 as well.

### SBT
Used as the build tool for Scala project and classes. The directory structure has been defined to meet the expectation of SBT. 
Specific files such as  `build.sbt` and `plugins.sbt` are defined to instruct the build tool.

### Docker
Docker is used as the containarizing platform for this application. The `Dockerfile` defines the multi-staged build process of the application.

The `docker-compose.yml` is stating up the multi-container services initializing the database and the application.

### MySQL
The database engine of the application. Starts up with a Docker image from the  [docker hub](https://hub.docker.com/_/mysql).

### Spring Boot
The Java libraries have been included to provide framework support of Spring. Support of `spring boot web`, `spring boot data jpa` and `spring boot freemarker` have been added.

### Apache Freemarker
The template engine to generate HTML templates.

## How to build?

### With docker-compose
1. The Docker runtime has to be installed into the host.
2. Run `docker-compose.yml` file by executing `docker-compose up` command. Alternatively, `docker-compose up -d` will start the containers in detached mode.
3. See `http://localhost:8080//article"` in the browser.

### With Dockerfile
1. The Docker runtime has to be installed into the host.
2. Build the `Dockerfile` by switching into the project directory and running the command `docker build -t <your_image_name>:tag .`
3. Download MySQL docker image with `docker pull mysql:latest` command.
4. Run `docker run -d 
   --name mysql-container 
   -e MYSQL_ROOT_PASSWORD=root 
   -e MYSQL_USER=user 
   -e MYSQL_PASSWORD=password 
   -e MYSQL_DATABASE=base_scala_web_app 
   -p 3306:3306 
   mysql:latest` command to start the container.
5. Run `docker run -d 
   -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql-db:3306/base_scala_web_app?useSSL=false&allowPublicKeyRetrieval=true&createDatabaseIfNotExist=true" 
   -e SPRING_DATASOURCE_USERNAME="user" 
   -e SPRING_DATASOURCE_PASSWORD="password" 
   -p 8080:8080 
   --name your_container_name 
   <your_image_name>:tag`
6. See `http://localhost:8080//article"` in the browser.

### With SBT
1. Install JDK 22 or higher.
2. Download and install [SBT](https://www.scala-sbt.org/download/).
3. Run `sbt assembly`.
4. Install MySQL in the host.
5. Navigate to `target\scala-3.6.4` directory.
6. Run command `java -jar scala-crud-app.jar`.
7. See `http://localhost:8080//article"` in the browser.
