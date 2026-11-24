package com.atlas.rabbitmq_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class QueueRequestDTO {
    
    // @NotBlank impide que se pasen valores vacíos o nulos, cumpliendo con la pauta de seguridad
    @NotBlank(message = "Error: El nombre de la cola no puede estar vacío.")
    private String queueName;
}