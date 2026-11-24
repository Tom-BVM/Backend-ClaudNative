package com.atlas.rabbitmq_service.service;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class RabbitAdminService {

    private final RabbitAdmin rabbitAdmin;

    public void createQueue(String queueName) {
        try {
            Queue queue = QueueBuilder.durable(queueName).build();
            rabbitAdmin.declareQueue(queue);
            log.info("✅ Cola creada exitosamente en RabbitMQ: {}", queueName);
        } catch (Exception e) {
            log.error("❌ Error al crear la cola {}: {}", queueName, e.getMessage());
        }
    }

    public void deleteQueue(String queueName) {
        try {
            rabbitAdmin.deleteQueue(queueName);
            log.info("🗑️ Cola eliminada exitosamente: {}", queueName);
        } catch (Exception e) {
            log.error("❌ Error al eliminar la cola {}: {}", queueName, e.getMessage());
        }
    }
}