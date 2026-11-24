package com.atlas.rabbitmq_service.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class NotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${atlas.rabbitmq.exchanges.main}")
    private String mainExchange;

    @Value("${atlas.rabbitmq.routing-keys.task}")
    private String taskRoutingKey;

    public void sendNotification(String message) {
        log.info("📤 Productor: Enviando mensaje a RabbitMQ -> {}", message);
        // Enviamos el mensaje al Exchange principal usando la llave de enrutamiento
        rabbitTemplate.convertAndSend(mainExchange, taskRoutingKey, message);
    }
}
