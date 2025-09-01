package org.example.controller;


import org.example.kafka.EventPublisher;
import org.example.store.OrderPlaced;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.rmi.server.UID;
import java.util.UUID;

@RestController
@RequestMapping("/publish")
public class PublishController {

    private final EventPublisher eventPublisher;

    public PublishController(EventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @PostMapping("/order")
    public ResponseEntity<String> publishOrder(@RequestBody String userId , @RequestBody double amount){

        String orderId = UUID.randomUUID().toString();
        String eventId = UUID.randomUUID().toString();
        OrderPlaced orderPlaced = new OrderPlaced(orderId , eventId , amount ,userId );
        eventPublisher.publish("orders.placed" ,orderPlaced ,orderId);
        return ResponseEntity.ok(orderId);

    }
}
