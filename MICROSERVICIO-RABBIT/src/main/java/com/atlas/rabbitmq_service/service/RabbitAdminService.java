package com.atlas.rabbitmq_service.service;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Exchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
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

    public void createExchange(String exchangeName, String type) {
        try {
            Exchange exchange = "topic".equalsIgnoreCase(type)
                    ? new TopicExchange(exchangeName, true, false)
                    : new DirectExchange(exchangeName, true, false);
            rabbitAdmin.declareExchange(exchange);
            log.info("✅ Exchange '{}' ({}) creado exitosamente en RabbitMQ", exchangeName, type);
        } catch (Exception e) {
            log.error("❌ Error al crear el exchange {}: {}", exchangeName, e.getMessage());
        }
    }

    public void deleteExchange(String exchangeName) {
        try {
            rabbitAdmin.deleteExchange(exchangeName);
            log.info("🗑️ Exchange '{}' eliminado exitosamente", exchangeName);
        } catch (Exception e) {
            log.error("❌ Error al eliminar el exchange {}: {}", exchangeName, e.getMessage());
        }
    }

    public void createBinding(String queueName, String exchangeName, String routingKey) {
        try {
            Binding binding = new Binding(queueName, Binding.DestinationType.QUEUE, exchangeName, routingKey, null);
            rabbitAdmin.declareBinding(binding);
            log.info("✅ Binding creado: {} -> {} [{}]", exchangeName, queueName, routingKey);
        } catch (Exception e) {
            log.error("❌ Error al crear binding {} -> {}: {}", exchangeName, queueName, e.getMessage());
        }
    }

    public void deleteBinding(String queueName, String exchangeName, String routingKey) {
        try {
            Binding binding = new Binding(queueName, Binding.DestinationType.QUEUE, exchangeName, routingKey, null);
            rabbitAdmin.removeBinding(binding);
            log.info("🗑️ Binding eliminado: {} -> {} [{}]", exchangeName, queueName, routingKey);
        } catch (Exception e) {
            log.error("❌ Error al eliminar binding {} -> {}: {}", exchangeName, queueName, e.getMessage());
        }
    }
}