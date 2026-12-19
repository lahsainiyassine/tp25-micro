# TP 25 : Conteneurisation des Microservices avec Docker + Découverte via Consul

## Structure
- `clientService/` (`Dockerfile`, port `8088`, DB `Micro_ClientDB`)
- `voitureService/` (`Dockerfile`, port `8089`, DB `Micro_VoitureDB`)
- `gatewayService/` (`Dockerfile`, port `8888`)
- `docker-compose.yml` (`mysql`, `consul:1.15.4`, `gateway-service`, `client-service`, `voiture-service`, `phpmyadmin`)

## Lancement
```bash
docker compose up -d --build
docker compose ps
```
- Consul UI : http://localhost:8500/
- phpMyAdmin : http://localhost:8081/
- Gateway : http://localhost:8888/


## Captures d'écran d'exécution

### 1. Stack `docker-compose.yml` + `Dockerfile` multi-services avec Consul
![Stack `docker-compose.yml` + `Dockerfile` multi-services avec Consul](screenshots/01-docker-compose-et-dockerfiles.png)

### 2. Validation des services Docker Compose (`docker compose config --services`)
![Validation des services Docker Compose (`docker compose config --services`)](screenshots/02-validation-docker-compose.png)

### 3. Tests unitaires et d'intégration des services
![Tests unitaires et d'intégration des services](screenshots/03-tests-services.png)
