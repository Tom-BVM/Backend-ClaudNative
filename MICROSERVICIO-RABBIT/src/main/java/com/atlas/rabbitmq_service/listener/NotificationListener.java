package com.atlas.rabbitmq_service.listener;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NotificationListener {

    
    @RabbitListener(queues = "${atlas.rabbitmq.queues.tasks}")
    public void processNotification(Message message, Channel channel) throws Exception {
        String body = new String(message.getBody());
        long deliveryTag = message.getMessageProperties().getDeliveryTag();

        try {
            log.info("📥 Consumidor: Procesando mensaje recibido -> {}", body);

            
            if (body.toLowerCase().contains("error")) {
                throw new IllegalArgumentException("Dato corrupto detectado en el mensaje.");
            }

            
            channel.basicAck(deliveryTag, false);
            log.info("✅ Mensaje procesado y confirmado (ACK enviado).");

        } catch (Exception e) {
            log.error("❌ Falla al procesar el mensaje: {}. Motivo: {}", body, e.getMessage());
            
            
            channel.basicNack(deliveryTag, false, false);
            log.warn("🚨 Mensaje problemático redirigido a la DLQ (Dead Letter Queue).");
        }
    }
}