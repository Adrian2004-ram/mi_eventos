package com.iesvdm.mi_eventos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class EventoDTO {

    private Long id;

    @NotBlank(message = "{error.vacio}")
    private String nombre;

    @NotBlank(message = "{error.vacio}")
    private String descripcion;

    private LocalDateTime fechaHora;

    @NotBlank(message = "{error.vacio}")
    private String lugar;

    private double precioBase;

    private double recargoGrada;

    private double recargoVip;


}
