package com.atlas.rabbitmq_service.controller;

import com.atlas.rabbitmq_service.dto.QueueRequestDTO;
import com.atlas.rabbitmq_service.service.RabbitAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/rabbitmq")
@RequiredArgsConstructor
public class RabbitAdminController {

    private final RabbitAdminService adminService;

    @PostMapping("/queues")
    public ResponseEntity<String> createQueue(@Valid @RequestBody QueueRequestDTO request) {
        String queueName = request != null ? request.getQueueName() : null;
        if (queueName == null || queueName.isBlank()) {
            return ResponseEntity.badRequest().body("El nombre de la cola es obligatorio.");
        }

        String normalizedQueueName = queueName.trim();
        adminService.createQueue(normalizedQueueName);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Comando ejecutado: Cola '" + normalizedQueueName + "' creada.");
    }

    @DeleteMapping("/queues/{queueName}")
    public ResponseEntity<String> deleteQueue(@PathVariable("queueName") String queueName) {
        if (queueName == null || queueName.isBlank()) {
            return ResponseEntity.badRequest().body("El nombre de la cola es obligatorio.");
        }

        String normalizedQueueName = queueName.trim();
        adminService.deleteQueue(normalizedQueueName);
        return ResponseEntity.ok("Comando ejecutado: Cola '" + normalizedQueueName + "' eliminada.");
    }
}