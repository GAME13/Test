package com.project.kafka.test;

import io.confluent.kafka.serializers.KafkaAvroDeserializer;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import java.util.Properties;

public class FirstConsumer {
//Write a Spring Boot component that consumes Kafka messages from a topic called "swift.transactions"
//            , validates their JSON format, and stores them in a database.
//                If a message is invalid, it must be sent to a topic called "swift.transactions.dlq".
    public static KafkaConsumer<String, GenericRecord> createConsumer(){


        String TOPIC_NAME = "test-topic";
        // Generate the truststore with the below command having already downloaded the client certificate
        // keytool -import -file ca.pem -alias CA -keystore client.truststore.jks

//        String sasl_username = "test";

        String sasl_username = "test1";

        String jaasTemplate = "org.apache.kafka.common.security.scram.ScramLoginModule required username=\"%s\";";
        String jaasConfig = String.format(jaasTemplate, sasl_username, null);

        Properties props = new Properties();
        props.setProperty("auto.register.schemas", "false");
        props.setProperty("bootstrap.servers", "kafka-65a9319-iamgauravmahajan-6917.h.aivencloud.com:23115");
        props.setProperty("security.protocol", "SASL_SSL");
        props.setProperty("sasl.mechanism", "SCRAM-SHA-256");
        props.setProperty("sasl.jaas.config", jaasConfig);
        props.setProperty("ssl.endpoint.identification.algorithm", "");
        props.setProperty("ssl.truststore.type", "jks");
        //Ensure you use the full path to the truststore
        props.setProperty("ssl.truststore.location", "D:\\Tools\\client.truststore.jks");
        props.setProperty("ssl.truststore.password", TRUSTSTORE_PASSWORD);
        props.setProperty("key.deserializer", StringDeserializer.class.getName());
        props.setProperty("value.deserializer", KafkaAvroDeserializer.class.getName());
        props.setProperty("group.id", "test-topic-quickstart-consumer");
        props.put("auto.offset.reset", "earliest");

        props.put("schema.registry.url", "https://kafka-65a9319-iamgauravmahajan-6917.h.aivencloud.com:23107");
        props.put("basic.auth.credentials.source", "USER_INFO");
        props.put("basic.auth.user.info","test1:");

        // Create Kafka consumer
        KafkaConsumer<String, GenericRecord> consumer = new KafkaConsumer<>(props);
        return consumer;
    }
}


