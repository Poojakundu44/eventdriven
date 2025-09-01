package org.example.idempotency;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class IdempotencyHandler {
    private final ProcessedEventRepository repo;

    public IdempotencyHandler(ProcessedEventRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public boolean markIfNotProcessed(String eventId){
        if (eventId == null) return true;
        boolean exists = repo.findByEventId(eventId).isPresent();
        if (exists) return false;
        repo.save(new ProcessedEvent(eventId));
        return true;
    }
}
