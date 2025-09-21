package com.example.ap_tpi_legacyback.listener;

import com.example.ap_tpi_legacyback.model.Product;
import com.example.ap_tpi_legacyback.service.ProductService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductEventListener {
    @Autowired
    private ProductService productService;

    @SqsListener("product-events-queue")  // queue name
    public void handleMessage(String messageJson) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(messageJson);

        String operation = node.get("operation").asText();

        if ("UPSERT".equalsIgnoreCase(operation)) {
            Product product = mapper.treeToValue(node.get("data"), Product.class);
            productService.upsertProduct(product);
        } else if ("DELETE".equalsIgnoreCase(operation)) {
            String id = node.get("data").get("id").asText();
            productService.deleteProduct(id);
        }
    }
}
