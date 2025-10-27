# DockerPortDiscovery

Небольшой сервис, чтобы получить рандомно-назначенный докером порт через http запрос. 
```
GET /containers/{containerId}/ports/{port}/{type=TCP}

52232
```


Необходимо прокинуть ему
docker-socks и указать его путь в DOCKER_HOST

Настройки взяты из
библиотеки [docker-java](https://github.com/docker-java/docker-java/blob/main/docs/getting_started.md)

* `DOCKER_HOST` The Docker Host URL, e.g. `tcp://localhost:2376` or `unix:///var/run/docker.sock`
* `DOCKER_TLS_VERIFY` enable/disable TLS verification (switch between `http` and `https` protocol)
* `DOCKER_CERT_PATH` Path to the certificates needed for TLS verification
* `DOCKER_CONFIG` Path for additional docker configuration files (like `.dockercfg`)