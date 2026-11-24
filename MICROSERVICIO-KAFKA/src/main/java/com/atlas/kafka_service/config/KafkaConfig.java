package com.atlas.kafka_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    public static final String TOPIC_CONTRATOS = "atlas.contratos.eventos";
    public static final String TOPIC_AUDITORIA = "atlas.auditoria.streaming";

    @Bean
    public NewTopic contratosTopic() {
        return TopicBuilder.name(TOPIC_CONTRATOS)
                .partitions(3)
                .replicas(3)
                .build();
    }

    @Bean
    public NewTopic auditoriaTopic() {
        return TopicBuilder.name(TOPIC_AUDITORIA)
                .partitions(3)
                .replicas(3)
                .config("retention.ms", "604800000")
                .build();
    }
}