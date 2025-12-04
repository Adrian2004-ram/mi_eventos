package com.iesvdm.mi_eventos.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ComprarEntradas {

    private Long id;
    private Long eventoId;
    private String nombreComprador;
    private String emailComprador;
    private int numeroEntradas;
    private double precioUnitario;
    private double precioTotal;
    private LocalDateTime fechaCompra;

}
