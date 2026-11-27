# Spring Kafka
## Description
This project is a very simple example of a Kafka application implemented in Spring.

The main purpose of this project is to learn how to use Kafka.

It has a multi-method consumer. The producer sends objects of types Foo1 and Bar1, which consumer receives of type Foo2 and Bar2.

The producer uses a JsonSerializer, consumer uses a ByteArrayDeserializer, together with a ByteArrayJacksonJsonMessageConverter, which converts to the required type of the listener method argument. We can't infer the type in this case (because the type is used to choose the method to call). We therefore configure type mapping on the producer and consumer side.

The MultiMethods @KafkaListener has 3 methods, one for each od the known objects and a fallback default method for others

## How to run
First of all run the docker-compose service, which will start a Kafka broker. Then just run the application from KafkaApplication class.

Example of a request:
POST localhost:8080/send/foo/someMessage
POST localhost:8080/send/bar/someMessage
POST localhost:8080/send/unknown/someMessage