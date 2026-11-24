package com.atlas.kafka_service.controller;

import com.atlas.kafka_service.dto.AuditoriaEventoDTO;
import com.atlas.kafka_service.dto.ContratoEventoDTO;
import com.atlas.kafka_service.producer.EventoProducer;
import com.atlas.kafka_service.service.KafkaAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/kafka")
@RequiredArgsConstructor
public class KafkaController {

    private final EventoProducer eventoProducer;
    private final KafkaAdminService kafkaAdminService;

    @PostMapping("/contratos")
    public Object publicarContrato(@RequestBody ContratoEventoDTO dto) {
        eventoProducer.enviarEventoContrato(dto);
        return Map.of(
                "status", "ENVIADO",
                "topico", "atlas.contratos.eventos",
                "contratoId", String.valueOf(dto.getContratoId())
        );
    }

    @PostMapping("/auditoria")
    public Object publicarAuditoria(@RequestBody AuditoriaEventoDTO dto) {
        eventoProducer.enviarEventoAuditoria(dto);
        return Map.of(
                "status", "ENVIADO",
                "topico", "atlas.auditoria.streaming",
                "origen", dto.getMicroservicioOrigen()
        );
    }

    @GetMapping("/admin/topicos")
    public Object listarTopicos() throws Exception {
        return kafkaAdminService.listarTopicos();
    }

    @PostMapping("/admin/topicos")
    public Object crearTopico(
            @RequestParam String nombre,
            @RequestParam(defaultValue = "3") int particiones,
            @RequestParam(defaultValue = "3") short replicas) throws Exception {
        kafkaAdminService.crearTopico(nombre, particiones, replicas);
        return Map.of("mensaje", "Topico creado: " + nombre);
    }

    @PutMapping("/admin/topicos/{nombre}/retencion")
    public Object actualizarRetencion(
            @PathVariable String nombre,
            @RequestParam String retentionMs) throws Exception {
        kafkaAdminService.actualizarRetencionTopico(nombre, retentionMs);
        return Map.of("mensaje", "Retencion actualizada para " + nombre);
    }

    @DeleteMapping("/admin/topicos/{nombre}")
    public Object eliminarTopico(@PathVariable String nombre) throws Exception {
        kafkaAdminService.eliminarTopico(nombre);
        return Map.of("mensaje", "Topico eliminado: " + nombre);
    }
}