plugins {
    id("salesrobot-docs.java")
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":salesrobot-docs-java-core"))
    implementation(project(":salesrobot-docs-java-client-okhttp"))
}

tasks.withType<JavaCompile>().configureEach {
    // Allow using more modern APIs, like `List.of` and `Map.of`, in examples.
    options.release.set(9)
}

application {
    // Use `./gradlew :salesrobot-docs-java-example:run` to run `Main`
    // Use `./gradlew :salesrobot-docs-java-example:run -Pexample=Something` to run `SomethingExample`
    mainClass = "com.salesrobot_docs.api.example.${
        if (project.hasProperty("example"))
            "${project.property("example")}Example"
        else
            "Main"
    }"
}
