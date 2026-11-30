ThisBuild / organization := "io.github.mfirry"
ThisBuild / scalaVersion := "3.10.1"

name := "realistikstudios"

lazy val root = (project in file(".")).settings(
  libraryDependencies ++= Seq(
    "org.typelevel" %% "cats-effect" % "3.7.0"
  )
)
