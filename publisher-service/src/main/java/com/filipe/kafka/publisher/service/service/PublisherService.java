package com.filipe.kafka.publisher.service.service;

import com.filipe.kafka.publisher.service.event.EventMessage;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PublisherService {

    private KafkaTemplate<String, EventMessage> producerTemplate;

    public void sendMessage( EventMessage eventMessage ){
        System.out.println( "Sending = "+ eventMessage );
        producerTemplate.send( new GenericMessage<>( eventMessage ) );
    }
}
