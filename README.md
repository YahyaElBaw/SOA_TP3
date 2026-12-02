# TP3 SOA — Microservices avec Spring Boot et Spring Cloud

Atelier SOA (L3 MDW — ISET) mettant en œuvre une architecture microservices complète avec **Spring Boot 3.3.5** et **Spring Cloud 2023.0.3** (Java 17).

## Architecture des microservices

1. **`ConfigService/`** (port `8888`) : Serveur de configuration centralisée (`@EnableConfigServer`) servant les propriétés situées dans `ConfigService/src/main/resources/myConfig`.
2. **`DiscoveryService/`** (port `8761`) : Annuaire de services Netflix Eureka (`@EnableEurekaServer`).
3. **`ProductService/`** (port `8080`, instances multiples possibles via `--server.port=8081` / `8082`) : Microservice de gestion de produits avec Spring Data JPA, base en mémoire H2 (`DummyDataCLR`), et Spring Boot Actuator.
4. **`ProxyService/`** (port `9999`) : API Gateway réactive basée sur **Spring Cloud Gateway** et **LoadBalancer**, routant `/product-service/**` vers `lb://product-service` avec le filtre `StripPrefix=1`.

## Ordre de démarrage

Démarrer les services dans cet ordre exact :

```bash
# 1. Serveur de configuration (port 8888)
cd ConfigService && mvn spring-boot:run

# 2. Serveur d'enregistrement Eureka (port 8761)
cd DiscoveryService && mvn spring-boot:run

# 3. Microservice Produits (port 8080, puis optionnellement 8081)
cd ProductService && mvn spring-boot:run

# 4. API Gateway / Proxy (port 9999)
cd ProxyService && mvn spring-boot:run
```

> **Note sur `ConfigService` :** Dans `ConfigService/src/main/resources/application.properties`, la propriété `spring.cloud.config.server.git.uri` est configurée par défaut sur le dépôt local (`file:///D:/L3MDW/SOA/TP3`) avec `search-paths=ConfigService/src/main/resources/myConfig`. Après clonage sur une autre machine, adaptez ce chemin vers le dossier cloné ou utilisez `https://github.com/YahyaElBaw/SOA_TP3.git`.

## Endpoints de test

- **ConfigService :** `http://localhost:8888/product-service/main`
- **Dashboard Eureka :** `http://localhost:8761`
- **ProductService (direct) :** `http://localhost:8080/produits` et `http://localhost:8080/messages`
- **Via ProxyService (Load Balancing) :** `http://localhost:9999/product-service/messages` et `http://localhost:9999/product-service/produits`
- **Actuator :** `http://localhost:8080/actuator/health`
