package com.atlas.kafka_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContratoEventoDTO {
    private Long contratoId;
    private Long empresaId;
    private Long clienteId;
    private String accion;
    private Double monto;
    private LocalDateTime fechaEvento = LocalDateTime.now();
}