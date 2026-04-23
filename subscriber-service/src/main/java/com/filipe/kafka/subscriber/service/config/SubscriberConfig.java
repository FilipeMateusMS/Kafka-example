package com.filipe.kafka.subscriber.service.config;

import com.filipe.kafka.subscriber.service.event.EventMessage;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@Configuration
public class SubscriberConfig {

    String bootstrapServers = "localhost:9092";
    String groupId = "my-group-id-1";

    @Bean
    public ConsumerFactory<String, EventMessage> consumerFactory(){
        Map<String, Object> configProps = new HashMap<>();
        configProps.put( ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers );
        configProps.put( ConsumerConfig.GROUP_ID_CONFIG, groupId );
        // Wrapper de erro
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        // Deserializadores reais
        configProps.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, StringDeserializer.class);
        configProps.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, JsonDeserializer.class);
        configProps.put( ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest" );

        configProps.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);

        configProps.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        configProps.put( JsonDeserializer.VALUE_DEFAULT_TYPE, EventMessage.class );

        return new DefaultKafkaConsumerFactory<>( configProps );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, EventMessage> kafkaListenerContainerFactory(){
        ConcurrentKafkaListenerContainerFactory<String, EventMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory( consumerFactory() );
        return factory;
    }
}
