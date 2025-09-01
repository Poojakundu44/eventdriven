package org.example.events;

import jakarta.persistence.*;

import java.time.Instant;

@Table
@Entity(name = "event_store")
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String eventId;
    private String topic;

    @Lob
    private String payload;
    private Instant createdAt;

    public EventEntity() {
    }

    public EventEntity(String eventId, String topic, String payload) {
        this.eventId = eventId;
        this.topic = topic;
        this.payload = payload;
        this.createdAt = Instant.now();

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
