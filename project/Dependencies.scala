import sbt._

object Dependencies {

  val doobieVersion = "1.0.0-RC12"
  val flexmarkVersion = "0.64.8"
  val fs2Version = "3.16.0"
  val greenmailVersion = "2.1.17"
  val h2Version = "2.5.252"
  val munitVersion = "1.3.6"
  val munitScalacheckVersion = "1.3.1"
  val angusMailVersion = "2.0.5"
  val jsoupVersion = "1.24.1"
  val log4sVersion = "1.10.0"
  val logbackVersion = "1.6.8"
  val miniTestVersion = "2.9.6"
  val poiVersion = "5.4.1"

  val munit = Seq(
    "org.scalameta" %% "munit" % munitVersion,
    "org.scalameta" %% "munit-scalacheck" % munitScalacheckVersion
  )

  val fs2 = Seq(
    "co.fs2" %% "fs2-core" % fs2Version
  )

  val fs2io = Seq(
    "co.fs2" %% "fs2-io" % fs2Version
  )

  val miniTest = Seq(
    // https://github.com/monix/minitest
    // Apache 2.0
    "io.monix" %% "minitest" % miniTestVersion,
    "io.monix" %% "minitest-laws" % miniTestVersion
  )

  // https://github.com/Log4s/log4s;ASL 2.0
  val loggingApi = Seq(
    "org.log4s" %% "log4s" % log4sVersion
  )

  val logback = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion
  )

  // Eclipse Angus, the successor of com.sun.mail
  val angusMail = Seq(
    "org.eclipse.angus" % "imap" % angusMailVersion,
    "org.eclipse.angus" % "smtp" % angusMailVersion,
    "org.eclipse.angus" % "gimap" % angusMailVersion
  )

  val greenmail = Seq(
    ("com.icegreen" % "greenmail" % greenmailVersion).excludeAll(
      // The split Angus modules above implement it already.
      "org.eclipse.angus" % "jakarta.mail",
      "junit" % "junit",
      "org.hamcrest" % "hamcrest-core",
      "org.hamcrest" % "hamcrest-all"
    )
  )

  val poi = Seq(
    "org.apache.poi" % "poi" % poiVersion,
    //  "org.apache.poi" % "poi-ooxml" % poiVersion,
    "org.apache.poi" % "poi-scratchpad" % poiVersion
  ).map(
    _.excludeAll(
      ExclusionRule("commons-logging")
    )
  )

  val doobie = Seq(
    "org.tpolecat" %% "doobie-core" % doobieVersion
  )
  val h2 = Seq(
    "com.h2database" % "h2" % h2Version
  )

  val flexmark = Seq(
    "com.vladsch.flexmark" % "flexmark" % flexmarkVersion,
    "com.vladsch.flexmark" % "flexmark-ext-tables" % flexmarkVersion,
    "com.vladsch.flexmark" % "flexmark-ext-gfm-strikethrough" % flexmarkVersion
  ).map(
    _.excludeAll(
      ExclusionRule("junit"),
      ExclusionRule("hamcrest-core")
    )
  )

  val jsoup = Seq(
    "org.jsoup" % "jsoup" % jsoupVersion
  )
}
