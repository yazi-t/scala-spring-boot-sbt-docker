ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.6.4"

lazy val root = (project in file("."))
  .settings(
    name := "com.base.crud.app",
    version := "1.0.0",
    libraryDependencies ++= Seq("org.springframework.boot" % "spring-boot-starter-web" % "3.4.5",
      "org.springframework.boot" % "spring-boot-starter-data-jpa" % "3.4.5",
      "com.mysql" % "mysql-connector-j" % "8.0.33",
      "org.scala-lang.modules" %% "scala-java8-compat" % "1.0.2",
      "org.springframework.boot" % "spring-boot-starter-freemarker" % "3.4.5",
      "org.webjars" % "bootstrap" % "5.3.3",
      "org.webjars.npm" % "bootstrap-icons" % "1.11.3"),
  )

enablePlugins(AssemblyPlugin)

assembly / assemblyMergeStrategy := {
  case PathList(ps@_*) if ps.contains("module-info.class") => MergeStrategy.concat
  case PathList("META-INF", "spring-configuration-metadata.json") => MergeStrategy.concat
  case PathList("META-INF", "additional-spring-configuration-metadata.json") => MergeStrategy.concat
  case PathList("META-INF", "spring.handlers") => MergeStrategy.concat
  case PathList("META-INF", "spring.schemas") => MergeStrategy.concat
  case PathList("META-INF", "spring.factories") => MergeStrategy.concat
  case PathList("META-INF", "web-fragment.xml") => MergeStrategy.concat
  case PathList("META-INF", "spring-autoconfigure-metadata.properties") => MergeStrategy.concat
  case PathList("META-INF", "spring", "aot.factories") => MergeStrategy.concat
  case PathList("META-INF", "spring", "org.springframework.boot.autoconfigure.AutoConfiguration.imports") => MergeStrategy.concat
  case x => MergeStrategy.defaultMergeStrategy(x)
}

assembly / assemblyJarName := "scala-crud-app.jar"