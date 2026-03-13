plugins {
    application
    id("com.gradleup.shadow")
}

application {
    mainClass.set("app.Main")
}

dependencies {
    implementation(project(":api-lib"))
    // Add the api-lib's 'api' source set output directly as a dependency.
    // This is what convention plugins do under the hood:
    //   fun ProjectDependency.api() = sourceSet("api").output
    // The output includes build/classes/java/api which doesn't exist
    // when the source set has no Java files.
    implementation(evaluationDependsOn(":api-lib").sourceSets.getByName("api").output)
}
