package com.filipe.kafka.subscriber.service.service;

import com.filipe.kafka.subscriber.service.event.EventMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class SubscriberService {

    @KafkaListener( topics = "MY.TEST.TOPIC.1", groupId = "my-group-id-1")
    public void consume( @Payload EventMessage eventMessage ){
        System.out.println( "Mensagem recebida= " + eventMessage.message() );
    }
}
