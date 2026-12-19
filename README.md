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

## Capture d'écran d'exécution

Commande exécutée : `.\mvnw.cmd test (clientService, voitureService, gatewayService)`

![Capture d'exécution - tp25-micro](screenshots/execution.png)
