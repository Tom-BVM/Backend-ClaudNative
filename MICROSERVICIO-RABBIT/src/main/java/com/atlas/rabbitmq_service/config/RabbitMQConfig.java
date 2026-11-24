package com.atlas.rabbitmq_service.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    
    @Value("${atlas.rabbitmq.exchanges.main}")
    private String mainExchangeName;

    @Value("${atlas.rabbitmq.exchanges.dlx}")
    private String dlxExchangeName;

    @Value("${atlas.rabbitmq.queues.tasks}")
    private String tasksQueueName;

    @Value("${atlas.rabbitmq.queues.dlq}")
    private String dlqName;

    @Value("${atlas.rabbitmq.routing-keys.task}")
    private String taskRoutingKey;

    @Value("${atlas.rabbitmq.routing-keys.deadletter}")
    private String deadLetterRoutingKey;

    
    @Bean
    public DirectExchange mainExchange() {
        return new DirectExchange(mainExchangeName, true, false);
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(dlxExchangeName, true, false);
    }

    
    @Bean
    public Queue tasksQueue() {
        return QueueBuilder.durable(tasksQueueName)
                .withArgument("x-dead-letter-exchange", dlxExchangeName) // Si falla, mándalo al DLX
                .withArgument("x-dead-letter-routing-key", deadLetterRoutingKey) // Con esta llave
                .build();
    }

    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(dlqName).build();
    }

    
    @Bean
    public Binding taskBinding(Queue tasksQueue, DirectExchange mainExchange) {
        return BindingBuilder.bind(tasksQueue).to(mainExchange).with(taskRoutingKey);
    }

    @Bean
    public Binding deadLetterBinding(Queue deadLetterQueue, DirectExchange deadLetterExchange) {
        return BindingBuilder.bind(deadLetterQueue).to(deadLetterExchange).with(deadLetterRoutingKey);
    }
}