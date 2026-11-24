package com.atlas.kafka_service.producer;

import com.atlas.kafka_service.config.KafkaConfig;
import com.atlas.kafka_service.dto.AuditoriaEventoDTO;
import com.atlas.kafka_service.dto.ContratoEventoDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventoProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void enviarEventoContrato(ContratoEventoDTO evento) {
        String key = String.valueOf(evento.getEmpresaId());
        kafkaTemplate.send(KafkaConfig.TOPIC_CONTRATOS, key, evento)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Contrato enviado a {} [partición={}, offset={}]",
                                KafkaConfig.TOPIC_CONTRATOS,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    } else {
                        log.error("Error enviando evento de contrato: {}", ex.getMessage());
                    }
                });
    }

    public void enviarEventoAuditoria(AuditoriaEventoDTO evento) {
        String key = evento.getMicroservicioOrigen();
        kafkaTemplate.send(KafkaConfig.TOPIC_AUDITORIA, key, evento)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Auditoría enviada a {} [partición={}, offset={}]",
                                KafkaConfig.TOPIC_AUDITORIA,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    } else {
                        log.error("Error enviando evento de auditoría: {}", ex.getMessage());
                    }
                });
    }
}