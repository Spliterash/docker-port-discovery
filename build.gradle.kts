plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
}

group = "ru.spliterash"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

dependencies {
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.config.yaml)


    implementation("com.github.docker-java:docker-java:3.6.0")
    implementation("com.github.docker-java:docker-java-transport-okhttp:3.6.0")
}
ktor {
    docker {
        localImageName.set("spliterash/docker-port-discovery")
        imageTag.set("1.0.0")

        externalRegistry.set(
            io.ktor.plugin.features.DockerImageRegistry.externalRegistry(
                hostname = providers.gradleProperty("CHERRY_PIZZA_NEXUS_URL"),
                namespace = provider { "spliterash" },
                project = provider { "docker-port-discovery" },
                username = providers.gradleProperty("CHERRY_PIZZA_NEXUS_USR"),
                password = providers.gradleProperty("CHERRY_PIZZA_NEXUS_PSW")
            )
        )
    }
}