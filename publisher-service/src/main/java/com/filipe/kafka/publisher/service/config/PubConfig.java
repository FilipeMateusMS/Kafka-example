package com.filipe.kafka.publisher.service.config;

import com.filipe.kafka.publisher.service.event.EventMessage;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class PubConfig {

    String bootstrapServers = "localhost:9092";
    String defaultTopic = "MY.TEST.TOPIC.1";

    @Bean
    public ProducerFactory<String, EventMessage> producerFactory(){
        Map<String, Object> configProps = new HashMap<>();
        configProps.put( JsonSerializer.ADD_TYPE_INFO_HEADERS, false ); // importante para headers de tipo, o padrão é true
        configProps.put( ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers );
        configProps.put( ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class );
        configProps.put( ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class );

        return new DefaultKafkaProducerFactory<>( configProps );
    }

    @Bean
    public KafkaTemplate<String, EventMessage> kafkaTemplate(){
        KafkaTemplate<String, EventMessage> template = new KafkaTemplate<>( producerFactory() );
        template.setDefaultTopic( defaultTopic );
        return template;
    }
}