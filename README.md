# 🚀 Utilização do Spring Boot + Kafka

## 📌 Descrição do Projeto

Este projeto simula a comunicação entre microsserviços utilizando **Apache Kafka** com **Spring Boot**.

A aplicação é composta por:

* **publisher-service** → responsável por enviar mensagens
* **subscriber-service** → responsável por consumir mensagens

### 🎯 Objetivo

Simular um fluxo real de mensageria onde um serviço publica eventos e outro consome, garantindo:

* Desacoplamento entre serviços
* Escalabilidade
* Processamento assíncrono
---

## ▶️ Subindo os containers com docker-compose.yml( Kafka + Kafka UI + Zookepper )

Execute o comando na raiz do projeto:

```bash id="a92gs5"
docker compose up -d
```

---

## 🌐 Acessando o Kafka UI

Abra no navegador:

```text id="ynq473"
http://localhost:8085
```

---

## ⚠️ Observações importantes

* Kafka estará disponível em:

```text id="150a2q"
localhost:9092
```


## 🔄 Fluxo da Aplicação

1. O **publisher-service** envia uma mensagem para um tópico Kafka
2. O Kafka armazena a mensagem
3. O **subscriber-service** consome a mensagem
4. A mensagem é processada

---

## 📤 Producer (Publisher), pode enviar uma mensagem da seguinte forma:

```java
kafkaTemplate.send("MY.TEST.TOPIC.1", eventMessage);
```

---

## 📥 Consumer (Subscriber)

```java
@KafkaListener(topics = "MY.TEST.TOPIC.1", groupId = "my-group-id")
public void consume(@Payload EventMessage eventMessage) {
    System.out.println("Mensagem recebida: " + eventMessage);
}
```

---

## ⚙️ Configurações principais

### Producer

```java
configProps.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);
configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
```

---

### Consumer

```java
configProps.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
configProps.put(JsonDeserializer.VALUE_DEFAULT_TYPE, EventMessage.class);
configProps.put(JsonDeserializer.TRUSTED_PACKAGES, "com.filipe.kafka.subscriber");
```

---

## ⚠️ Problema resolvido no projeto

Durante o desenvolvimento foi identificado o erro:

```text
ClassNotFoundException: com.filipe.kafka.publisher.service.event.EventMessage
```

### ✔ Causa:

* Kafka enviava metadata (`@class`) com pacote do producer
* Consumer não possuía essa classe

### ✔ Solução:

* Desabilitar headers de tipo no producer
* Ignorar headers no consumer
* Definir tipo fixo no deserializer

---

# 🧠 Apache Kafka - Guia Rápido

## 📌 O que é o Kafka?

O Apache Kafka é uma plataforma distribuída de streaming usada para:

* Mensageria assíncrona
* Processamento de eventos
* Integração entre sistemas

---

## 🧱 Conceitos principais

### 📨 Producer

Responsável por enviar mensagens

---

### 📥 Consumer

Responsável por ler mensagens

---

### 🧾 Topic

Canal onde as mensagens são armazenadas

---

### 📦 Partition

Divisão de um tópico para paralelismo

---

### 👥 Consumer Group

Grupo de consumidores que compartilham a leitura

---

### 📍 Offset

Posição da mensagem dentro da partição

---

## 📌 Observações importantes

* Kafka não remove mensagens após consumo
* Mensagens permanecem conforme política de retenção
* Consumers podem reler mensagens

