package org.example.projection;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface OrderDocumentRepository extends ElasticsearchRepository<OrderDocument , String> {
}
