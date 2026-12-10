plugins {
    java
}

group = "cho.info"
version = rootProject.version

val agentJar = layout.projectDirectory.file("libs/universal-mixin.jar")
val roomPlannerJarOverride = providers.gradleProperty("roomPlannerJar")
val roomPlannerJar = rootProject.tasks.named<Jar>("shadowJar")

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 17
    options.encoding = "UTF-8"
}

dependencies {
    compileOnly(files(agentJar))
    compileOnly(project(":"))
}

val modJar = tasks.named<Jar>("jar")

val plannerTestSources = rootProject.extensions.getByType<SourceSetContainer>()["test"]
val testWithMod = tasks.register<JavaExec>("testWithMod") {
    description = "Runs the planner regression tests with the real UniversalMixin agent."
    group = "verification"
    dependsOn(modJar, rootProject.tasks.named("testClasses"))
    classpath = plannerTestSources.runtimeClasspath
    mainClass = "FurnitureColorTest"
    systemProperty("roomplanner.test.mod", "true")
    doFirst {
        jvmArgs("-javaagent:${agentJar.asFile.absolutePath}=${modJar.get().archiveFile.get().asFile.absolutePath}")
    }
}

tasks.named("check") {
    dependsOn(testWithMod)
}

tasks.register<Exec>("run") {
    group = "application"
    description = "Starts the room planner with the external UniversalMixin mod."
    dependsOn(modJar)
    if (!roomPlannerJarOverride.isPresent) {
        dependsOn(roomPlannerJar)
    }

    doFirst {
        val targetJar = if (roomPlannerJarOverride.isPresent) {
            rootProject.file(roomPlannerJarOverride.get())
        } else {
            roomPlannerJar.get().archiveFile.get().asFile
        }
        check(agentJar.asFile.isFile) {
            "Missing libs/universal-mixin.jar. Copy the bundled UniversalMixin agent JAR here."
        }
        check(targetJar.isFile) {
            "Room planner JAR not found: $targetJar. " +
                "Specify -ProomPlannerJar=/absolute/path/to/roomplanner.jar."
        }
        val javaExecutable = javaToolchains.launcherFor(java.toolchain)
            .get().executablePath.asFile.absolutePath
        commandLine(
            javaExecutable,
            "-javaagent:${agentJar.asFile.absolutePath}=${modJar.get().archiveFile.get().asFile.absolutePath}",
            "-jar", targetJar.absolutePath
        )
    }
}
