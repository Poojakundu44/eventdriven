package org.example.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.example.events.EventEntity;
import org.example.events.EventStoreRepository;
import org.example.idempotency.IdempotencyHandler;
import org.example.projection.ProjectionService;
import org.example.store.OrderPlaced;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
public class EventConsumer {

    private final IdempotencyHandler idempotency;
    private final EventStoreRepository storeRepo;
    private final ProjectionService projectionService;
    private final ObjectMapper mapper;

    public EventConsumer(IdempotencyHandler idempotency, EventStoreRepository storeRepo, ProjectionService projectionService, ObjectMapper mapper) {
        this.idempotency = idempotency;
        this.storeRepo = storeRepo;
        this.projectionService = projectionService;
        this.mapper = mapper;
    }


    @KafkaListener(topics = "orders.placed" ,groupId = "event-driven-group")
    @Transactional
    public void onOrderPlaced(ConsumerRecord<String , String> record , Acknowledgment ack) throws Exception {
        String payload = record.value();
        OrderPlaced ov =mapper.readValue(payload , OrderPlaced.class);
        String eventId = ov.getEventId();
        boolean ok = idempotency.markIfNotProcessed(eventId);


        if(!ok) {
            ack.acknowledge(); return;
        }

        storeRepo.save(new EventEntity(eventId , "orders.placed" ,payload));
        projectionService.projectOrder(ov.getOrderId() , ov.getUserId() , ov.getAmount());
        ack.acknowledge();
    }
}