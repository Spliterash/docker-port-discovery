package ru.spliterash.dockerPortDiscovery

import com.github.dockerjava.api.exception.NotFoundException
import com.github.dockerjava.api.model.ExposedPort
import com.github.dockerjava.api.model.InternetProtocol
import com.github.dockerjava.core.DefaultDockerClientConfig
import com.github.dockerjava.core.DockerClientImpl
import com.github.dockerjava.okhttp.OkDockerHttpClient
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*


fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    val config = DefaultDockerClientConfig.createDefaultConfigBuilder().build()
    val httpClient = OkDockerHttpClient.Builder()
        .dockerHost(config.dockerHost)
        .build()

    val client = DockerClientImpl.getInstance(config, httpClient)
    routing {
        get("/containers/{containerId}/ports/{port}/{type?}") {
            val response = try {
                client.inspectContainerCmd(call.parameters["containerId"]!!)
                    .exec()
            } catch (_: NotFoundException) {
                return@get call.respondText("Not found container", status = HttpStatusCode.NotFound)
            }
            val port = response.networkSettings.ports.bindings[ExposedPort(
                call.parameters["port"]!!.toInt(),
                InternetProtocol.parse(call.parameters["type"] ?: "tcp")
            )]
                ?.firstOrNull { it.hostIp == "0.0.0.0" }
                ?.hostPortSpec

            if (port == null)
                call.respondText("Not found port", status = HttpStatusCode.NotFound)
            else
                call.respondText(port)
        }
    }
}
