package com.filipe.kafka.publisher.service.controller;

import com.filipe.kafka.publisher.service.event.EventMessage;
import com.filipe.kafka.publisher.service.service.PublisherService;
import jdk.jfr.Event;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService service;

    @PostMapping( "publish/text" )
    public void publishMessage(@RequestBody EventMessage body ){
        System.out.println( "Request received = " + body );
        service.sendMessage( body );
    }
}
