package com.atlas.kafka_service.listener;

import com.atlas.kafka_service.config.KafkaConfig;
import com.atlas.kafka_service.dto.AuditoriaEventoDTO;
import com.atlas.kafka_service.dto.ContratoEventoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EventoListener {

    @KafkaListener(
            topics = KafkaConfig.TOPIC_CONTRATOS,
            groupId = "atlas-contratos-group",
            properties = {"spring.json.value.default.type=com.atlas.kafka_service.dto.ContratoEventoDTO"}
    )
    public void consumirEventoContrato(ContratoEventoDTO evento) {
        log.info("[CONTRATOS-GROUP] Procesando contrato ID={} | Acción={} | Empresa={} | Monto={}",
                evento.getContratoId(), evento.getAccion(), evento.getEmpresaId(), evento.getMonto());
    }

    @KafkaListener(
            topics = KafkaConfig.TOPIC_AUDITORIA,
            groupId = "atlas-auditoria-group",
            properties = {"spring.json.value.default.type=com.atlas.kafka_service.dto.AuditoriaEventoDTO"}
    )
    public void consumirEventoAuditoria(AuditoriaEventoDTO evento) {
        log.info("[AUDITORIA-GROUP] Origen={} | Usuario={} | Operación={} | Detalle={}",
                evento.getMicroservicioOrigen(), evento.getUsuario(), evento.getOperacion(), evento.getDetalle());
    }
}