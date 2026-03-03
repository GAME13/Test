//package com.project.kafka.test;
//
//import org.apache.kafka.clients.consumer.ConsumerConfig;
//import org.apache.kafka.common.serialization.StringDeserializer;
//
//import java.util.Properties;
//
//public class AppConfig {
//    //    private static final String ROOT_PATH           = System.getProperty("user.home", ".");
//    public static String BOOTSTRAP_SERVERS = "kafka-65a9319-iamgauravmahajan-6917.h.aivencloud.com:23106";
//    public static String SCHEMA_REGISTRY_URL = "https://avnadmin:@kafka-65a9319-iamgauravmahajan-6917.h.aivencloud.com:23106";
//    public static String CREDENTIALS_SOURCE = "avnadmin";
//    public static String AUTH_USER_INFO = "avnadmin";
//    public static String TEST_TOPIC = "user_activity_data_gen";
//    public static String CREDENTIALS_PATH = "D:\\Tools";
//
//
//    public static int totalConsumerThreads = 3;
//    public static int messagesPerSecond = 16;
//    public static int totalMessagesToSent = 10000;
//    public static int keyspaceSizeUpper = 100;
//    public static int payloadSize = 400;
//
////    public static Properties getProducerProps() {
////        var properties = new Properties();
////        properties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS);
////        properties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getCanonicalName());
////        properties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class.getCanonicalName());
////        properties.put(ProducerConfig.ACKS_CONFIG, "1");
////        return setRegistryConfig(setSecurityConfig(properties));
////    }
//
//    public static Properties getConsumerProps() {
//        var properties = new Properties();
//        properties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, AppConfig.BOOTSTRAP_SERVERS);
//        properties.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getCanonicalName());
//        properties.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getCanonicalName());
//        properties.put(ConsumerConfig.GROUP_ID_CONFIG, "parallel-group-0");
//        properties.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "latest");
//        properties.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "false");
//        return setRegistryConfig(setSecurityConfig(properties));
//    }
//
//    public static Properties setSecurityConfig(Properties properties) {
//        properties.put("security.protocol", "SSL");
//        properties.put("ssl.truststore.location", AppConfig.CREDENTIALS_PATH + "\\client.truststore.jks");
//        properties.put("ssl.truststore.password", "changeit");
//        properties.put("ssl.keystore.type", "PKCS12");
////        properties.put("ssl.keystore.location", AppConfig.CREDENTIALS_PATH + "/client.keystore.p12");
////        properties.put("ssl.keystore.password", "changeit");
////        properties.put("ssl.key.password", "changeit");
//        return properties;
//    }
//
//    public static Properties setRegistryConfig(Properties properties) {
//        properties.put("schema.registry.url", SCHEMA_REGISTRY_URL);
//        properties.put("basic.auth.credentials.source", CREDENTIALS_SOURCE);
//        properties.put("basic.auth.user.info", AUTH_USER_INFO);
//        return properties;
//    }
//}
