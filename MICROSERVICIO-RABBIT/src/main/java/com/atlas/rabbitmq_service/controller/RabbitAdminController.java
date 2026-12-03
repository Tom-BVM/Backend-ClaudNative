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

    @PostMapping("/exchanges")
    public ResponseEntity<String> createExchange(
            @RequestParam("name") String name,
            @RequestParam(value = "type", defaultValue = "direct") String type) {
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().body("El nombre del exchange es obligatorio.");
        }

        String normalizedName = name.trim();
        String normalizedType = type.trim().toLowerCase();
        adminService.createExchange(normalizedName, normalizedType);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Comando ejecutado: Exchange '" + normalizedName + "' (" + normalizedType + ") creado.");
    }

    @DeleteMapping("/exchanges/{name}")
    public ResponseEntity<String> deleteExchange(@PathVariable("name") String name) {
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().body("El nombre del exchange es obligatorio.");
        }

        String normalizedName = name.trim();
        adminService.deleteExchange(normalizedName);
        return ResponseEntity.ok("Comando ejecutado: Exchange '" + normalizedName + "' eliminado.");
    }

    @PostMapping("/bindings")
    public ResponseEntity<String> createBinding(
            @RequestParam("queueName") String queueName,
            @RequestParam("exchangeName") String exchangeName,
            @RequestParam("routingKey") String routingKey) {
        if (queueName == null || queueName.isBlank() || exchangeName == null || exchangeName.isBlank()) {
            return ResponseEntity.badRequest().body("queueName y exchangeName son obligatorios.");
        }

        adminService.createBinding(queueName.trim(), exchangeName.trim(), routingKey.trim());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Comando ejecutado: Binding creado entre '" + exchangeName.trim() + "' y '" + queueName.trim() + "'.");
    }

    @DeleteMapping("/bindings")
    public ResponseEntity<String> deleteBinding(
            @RequestParam("queueName") String queueName,
            @RequestParam("exchangeName") String exchangeName,
            @RequestParam("routingKey") String routingKey) {
        if (queueName == null || queueName.isBlank() || exchangeName == null || exchangeName.isBlank()) {
            return ResponseEntity.badRequest().body("queueName y exchangeName son obligatorios.");
        }

        adminService.deleteBinding(queueName.trim(), exchangeName.trim(), routingKey.trim());
        return ResponseEntity.ok("Comando ejecutado: Binding eliminado entre '" + exchangeName.trim() + "' y '" + queueName.trim() + "'.");
    }
}