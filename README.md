# 🔔 Comunicación Asíncrona con Apache Kafka y Spring Boot

Este proyecto demuestra cómo implementar **comunicación asíncrona entre microservicios** usando **Apache Kafka** y contenedores **Docker**.  
Incluye dos microservicios Spring Boot:

- **str-producer**: microservicio productor que envía mensajes a un topic de Kafka.
- **str-consumer**: microservicio consumidor que recibe y procesa los mensajes de forma asíncrona.

Se utiliza **Kafdrop** como interfaz web para inspeccionar topics y mensajes de Kafka en tiempo real.

---

## 🚀 Objetivo del proyecto

- Implementar un **sistema de mensajería asíncrona** desacoplado.
- Practicar el uso de **Kafka con Spring Boot**.
- Orquestar servicios con **Docker Compose**.
- Monitorear topics, offsets y mensajes mediante **Kafdrop**.

---

## 🧩 Arquitectura del proyecto

Cliente / Productor ----> Kafka Broker ----> Consumidor


- El **productor** publica mensajes en un topic de Kafka.
- El **consumidor** se suscribe a ese topic y procesa los mensajes recibidos.
- Todos los servicios están dockerizados y coordinados mediante **Docker Compose**.
- **Kafdrop** permite visualizar topics, mensajes y offsets.

---


## ⚙️ Tecnologías utilizadas

- ☕ Java 21
- 🌱 Spring Boot
- 🐳 Docker & Docker Compose
- 🦄 Apache Kafka 7.6.0
- 🔍 Kafdrop (UI web)  

## 🐳 Docker Compose

El archivo docker-compose.yaml levanta tres servicios:

Zookeeper (puerto 2181)

Kafka Broker (puerto 9092)

Kafdrop (puerto 9000, UI web)

## ▶️ Ejecución del proyecto
1️⃣ Levantar Kafka y servicios con Docker Compose

docker-compose up -d

2️⃣ Iniciar microservicios Spring Boot

En terminales separadas:

cd str-producer
mvn spring-boot:run

cd str-consumer
mvn spring-boot:run

3️⃣ Verificar la comunicación

Envía mensajes desde str-producer.

str-consumer recibe y procesa los mensajes.

Observa los topics y mensajes en Kafdrop: http://localhost:9000.

---
## 📈 Funcionalidades principales

Publicación de mensajes en Kafka desde str-producer.

Consumo asíncrono de mensajes en str-consumer.

Desacoplamiento entre servicios: productores y consumidores no dependen directamente.

Monitoreo en tiempo real con Kafdrop (visualización de topics, offsets y mensajes).

Configuración flexible mediante variables de entorno y propiedades de Spring Boot.

---
## 👨‍💻 Autor

Carlos Pérez de la Cueva
