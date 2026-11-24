package com.atlas.rabbitmq_service.controller;

import com.atlas.rabbitmq_service.producer.NotificationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationProducer producer;

    @PostMapping
    public ResponseEntity<String> send(@RequestBody Map<String, String> payload) {
        String message = payload.get("message");

        if (message == null || message.isBlank()) {
            return ResponseEntity.badRequest().body("El campo 'message' es obligatorio");
        }

        producer.sendNotification(message);
        return ResponseEntity.ok("Mensaje inyectado en el sistema: " + message);
    }
}