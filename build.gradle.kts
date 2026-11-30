// Gradle script to build and run the SortCheckstyle project

plugins {
    base // to add a "clean" task to the root project
}

tasks.register("checkstyle") {
    dependsOn(":app:checkstyleMain")
    description = "Checks the style of all Java sourcecode."
}
tasks.register("ci") {
    dependsOn("build", ":app:javadoc", "runGoogle", "runOpenJdk", "runPuppy", "runSelf", "runSun")
    description = "Perform all continuous-integration checks."
}
tasks.register("run") {
    dependsOn(":app:run")
}
tasks.register("runCompress") {
    dependsOn(":app:runCompress")
    description = "Compress the default input."
}
tasks.register("runGoogle") {
    dependsOn(":app:runGoogle")
    description = "Process the Checkstyle configuration for Google Java Style."
}
tasks.register("runHelp") {
    dependsOn(":app:runHelp")
    description = "Display the usage message and then exit."
}
tasks.register("runNoSort") {
    dependsOn(":app:runNoSort")
    description = "Process the default input without sorting or compressing anything."
}
tasks.register("runOpenJdk") {
    dependsOn(":app:runOpenJdk")
    description = "Process the Checkstyle configuration for OpenJDK Java Style."
}
tasks.register("runPuppy") {
    dependsOn(":app:runPuppy")
    description = "Process the Checkstyle configuration for Checkstyle itself."
}
tasks.register("runSelf") {
    dependsOn(":app:runSelf")
    description = "Process the SortCheckstyle configuration file."
}
tasks.register("runSun") {
    dependsOn(":app:runSun")
    description = "Process the Checkstyle configuration for Sun's Java Style."
}

// Register cleanup tasks:

tasks.named("clean") {
    dependsOn(":app:clean")
}
