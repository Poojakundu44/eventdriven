package org.example.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventPublisher {


    private final KafkaTemplate<String , String> kafkaTemplate;
    private final ObjectMapper mapper;

    public EventPublisher(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper mapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.mapper = mapper;
    }

    public  void publish(String topic , Object event , String key){
        try {
            String payload = mapper.writeValueAsString(event);
            kafkaTemplate.send(topic , key ,payload);
        }
        catch (Exception e){
            throw new RuntimeException(e);

        }
    }

}
