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

    // 1. Exchanges: Direct (principal + DLX) y Topic
    @Bean
    public DirectExchange mainExchange() {
        return new DirectExchange(mainExchangeName, true, false);
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange("atlas.topic.exchange", true, false);
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(dlxExchangeName, true, false);
    }

    // 2. Cola 1 + DLQ 1 (Tareas / Notificaciones - Direct)
    @Bean
    public Queue tasksQueue() {
        return QueueBuilder.durable(tasksQueueName)
                .withArgument("x-dead-letter-exchange", dlxExchangeName)
                .withArgument("x-dead-letter-routing-key", deadLetterRoutingKey)
                .build();
    }

    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(dlqName).build();
    }

    // 3. Cola 2 + DLQ 2 (Contratos - Topic)
    @Bean
    public Queue contratosQueue() {
        return QueueBuilder.durable("atlas.contratos.queue")
                .withArgument("x-dead-letter-exchange", dlxExchangeName)
                .withArgument("x-dead-letter-routing-key", "dlq.contratos")
                .build();
    }

    @Bean
    public Queue contratosDlq() {
        return QueueBuilder.durable("atlas.contratos.dlq").build();
    }

    // 4. Cola 3 + DLQ 3 (Auditoría - Topic)
    @Bean
    public Queue auditoriaQueue() {
        return QueueBuilder.durable("atlas.auditoria.queue")
                .withArgument("x-dead-letter-exchange", dlxExchangeName)
                .withArgument("x-dead-letter-routing-key", "dlq.auditoria")
                .build();
    }

    @Bean
    public Queue auditoriaDlq() {
        return QueueBuilder.durable("atlas.auditoria.dlq").build();
    }

    // 5. Bindings Direct y Topic
    @Bean
    public Binding taskBinding(Queue tasksQueue, DirectExchange mainExchange) {
        return BindingBuilder.bind(tasksQueue).to(mainExchange).with(taskRoutingKey);
    }

    @Bean
    public Binding deadLetterBinding(Queue deadLetterQueue, DirectExchange deadLetterExchange) {
        return BindingBuilder.bind(deadLetterQueue).to(deadLetterExchange).with(deadLetterRoutingKey);
    }

    @Bean
    public Binding contratosTopicBinding(Queue contratosQueue, TopicExchange topicExchange) {
        return BindingBuilder.bind(contratosQueue).to(topicExchange).with("atlas.contratos.#");
    }

    @Bean
    public Binding contratosDlqBinding(Queue contratosDlq, DirectExchange deadLetterExchange) {
        return BindingBuilder.bind(contratosDlq).to(deadLetterExchange).with("dlq.contratos");
    }

    @Bean
    public Binding auditoriaTopicBinding(Queue auditoriaQueue, TopicExchange topicExchange) {
        return BindingBuilder.bind(auditoriaQueue).to(topicExchange).with("atlas.auditoria.#");
    }

    @Bean
    public Binding auditoriaDlqBinding(Queue auditoriaDlq, DirectExchange deadLetterExchange) {
        return BindingBuilder.bind(auditoriaDlq).to(deadLetterExchange).with("dlq.auditoria");
    }
}