package com.example.ap_tpi_legacyback.listener;

import com.example.ap_tpi_legacyback.model.User;
import com.example.ap_tpi_legacyback.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserEventListener {
    @Autowired
    private UserService userService;

    @SqsListener("user-events-queue")  // queue name
    public void handleMessage(String messageJson) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(messageJson);

        String operation = node.get("operation").asText();

        if ("UPSERT".equalsIgnoreCase(operation)) {
            User user = mapper.treeToValue(node.get("data"), User.class);
            userService.upsertUser(user);
        } else if ("DELETE".equalsIgnoreCase(operation)) {
            String id = node.get("data").get("id").asText();
            userService.deleteUser(id);
        }
    }
}
