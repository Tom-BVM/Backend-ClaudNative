package com.atlas.kafka_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditoriaEventoDTO {
    private String microservicioOrigen;
    private String usuario;
    private String operacion;
    private String detalle;
    private LocalDateTime timestamp = LocalDateTime.now();
}