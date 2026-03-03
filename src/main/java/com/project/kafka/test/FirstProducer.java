package com.project.kafka.test;

import io.confluent.kafka.serializers.KafkaAvroSerializer;
import org.apache.avro.generic.GenericRecord;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class FirstProducer {

//    private final static String BOOTSTRAP_SERVERS = "localhost:9091";

    public static KafkaProducer<String, GenericRecord> createProducer() {

        String TOPIC_NAME = "user_activity_data_gen";
        // Generate the truststore with the below command having already downloaded the client certificate
        // keytool -import -file ca.pem -alias CA -keystore client.truststore.jks
    

        String sasl_username = "test";
    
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
        props.setProperty("key.serializer", StringSerializer.class.getName());
        props.setProperty("value.serializer", KafkaAvroSerializer.class.getName());


        props.put("schema.registry.url", "https://kafka-65a9319-iamgauravmahajan-6917.h.aivencloud.com:23107");
        props.put("basic.auth.credentials.source", "USER_INFO");
        props.put("basic.auth.user.info","test:");

        return new KafkaProducer<>(props);

    }

}




