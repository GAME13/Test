package com.project.kafka.test;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.avro.generic.GenericRecord;


public class KafkaConsumerExample {
    public static void main(String[] args) throws IOException {

        String TOPIC_NAME = "test-topic";

        String avroSchema = "{\"type\": \"record\",\"name\": \"example\",\"namespace\": \"example\",\"doc\": \"example\"," +
                "\"fields\": [{\"type\": \"string\",\"name\": \"test\",\"doc\": \"my test\",\"namespace\": \"test\"," +
                "\"default\": \"default\"}]}";
        Schema schema = new Schema.Parser().parse(avroSchema);

        //startProducer(TOPIC_NAME, ,avroSchema);
        createAndRunConsumer(TOPIC_NAME);
    }

    public static void startProducer(String TOPIC_NAME, Schema schema){
        KafkaProducer<String, GenericRecord> producer =  FirstProducer.createProducer();

        try {
            // produce 100 messages
            for (int i = 0; i < 100; i++) {
                GenericRecord record_1 = new GenericData.Record(schema);
                String message = "Hello from Java using SSL " + (i + 1) + "!";

                record_1.put("test", message);
                Future<RecordMetadata> result = producer.send(new ProducerRecord<String, GenericRecord>(TOPIC_NAME, record_1));
                // wait until future is resolved to ensure it is sent.
                RecordMetadata recordData = result.get();

                System.out.printf("Message sent to offset: %d, partition: %d, value: %s ", recordData.offset(), recordData.partition(), record_1);
            }

        }catch (InterruptedException | ExecutionException ex) {
            // TODO Auto-generated catch block
            System.out.println(ex);
        } finally {
            producer.flush();
            producer.close();
        }
    }

    public static void createAndRunConsumer(String TOPIC_NAME){

        KafkaConsumer<String, GenericRecord> consumer= FirstConsumer.createConsumer();

        consumer.subscribe(Collections.singletonList(TOPIC_NAME));
        try {
            while (true) {
                ConsumerRecords<String, GenericRecord> records = consumer.poll(Duration.ofMillis(1000));
                System.out.println("Check--> "+consumer.assignment());
                for (ConsumerRecord<String, GenericRecord> record : records) {
                    System.out.printf("Recieved offset = %d, key = %s, value = %s ", record.offset(), record.key(), record.value());
                }
            }
        } finally {
            consumer.close();
        }
    }
}