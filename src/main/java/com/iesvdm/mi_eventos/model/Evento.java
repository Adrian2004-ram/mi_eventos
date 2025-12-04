package com.iesvdm.mi_eventos.model;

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
public class Evento {

    private Long id;
    private String nombre;
    private String descripcion;
    private LocalDateTime fechaHora;
    private String lugar;
    private double precioBase;
    private double recargoGrada;
    private double recargoVip;

}
