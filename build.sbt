ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.3"

libraryDependencies ++= Seq(
  "com.greenfossil" %% "commons-json" % "1.3.2",
  "org.slf4j" % "slf4j-simple" % "2.0.17"
)


lazy val root = (project in file("."))
  .settings(
    name := "githubLookup"
  )
