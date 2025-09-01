package org.example.projection;

import org.springframework.stereotype.Service;

@Service
public class ProjectionService {

    private final OrderDocumentRepository orderRepo;

    public ProjectionService(OrderDocumentRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    public void projectOrder(String orderId , String userId , double amount){
        OrderDocument doc = new OrderDocument(orderId , userId, amount);
        orderRepo.save(doc);
    }
}
