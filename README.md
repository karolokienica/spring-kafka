# Spring Kafka
## Description
This project is a very simple example of a Kafka application implemented in Spring.

The main purpose of this project is to learn how to use Kafka.

This example demonstrates the use of transactions, including container-managed transactions on the consumer side. The listener receives a batch of messages and sends them to another topic, all within one transaction.

## How to run
First of all run the docker-compose service, which will start a Kafka broker. Then just run the application from KafkaApplication class.

Example of a request:
POST localhost:8080/send/foos/a,b,c,d,e