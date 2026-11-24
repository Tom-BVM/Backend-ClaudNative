package com.atlas.kafka_service.service;

import org.apache.kafka.clients.admin.*;
import org.apache.kafka.common.config.ConfigResource;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ExecutionException;

@Service
public class KafkaAdminService {

    private final KafkaAdmin kafkaAdmin;

    public KafkaAdminService(KafkaAdmin kafkaAdmin) {
        this.kafkaAdmin = kafkaAdmin;
    }

    public Set<String> listarTopicos() throws ExecutionException, InterruptedException {
        try (AdminClient client = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            return client.listTopics().names().get();
        }
    }

    public void crearTopico(String nombre, int particiones, short replicas) throws ExecutionException, InterruptedException {
        try (AdminClient client = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            NewTopic nuevoTopico = new NewTopic(nombre, particiones, replicas);
            client.createTopics(Collections.singletonList(nuevoTopico)).all().get();
        }
    }

    public void actualizarRetencionTopico(String nombre, String retentionMs) throws ExecutionException, InterruptedException {
        try (AdminClient client = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            ConfigResource resource = new ConfigResource(ConfigResource.Type.TOPIC, nombre);
            ConfigEntry entry = new ConfigEntry("retention.ms", retentionMs);
            Map<ConfigResource, Collection<AlterConfigOp>> configs = Map.of(
                    resource, Collections.singletonList(new AlterConfigOp(entry, AlterConfigOp.OpType.SET))
            );
            client.incrementalAlterConfigs(configs).all().get();
        }
    }

    public void eliminarTopico(String nombre) throws ExecutionException, InterruptedException {
        try (AdminClient client = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            client.deleteTopics(Collections.singletonList(nombre)).all().get();
        }
    }
}