val scala3Version = "3.10.1"

lazy val root = project
  .in(file("."))
  .settings(
    name := "adventofcode-2026",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.3.6" % Test,
      "org.scala-lang.modules" %% "scala-parallel-collections" % "1.3.0",
      "com.github.tonivade" % "diesel" % "0.14",
      "org.pcollections" % "pcollections" % "5.0.0"
    )
  )
