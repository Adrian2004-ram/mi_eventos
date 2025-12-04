package com.iesvdm.mi_eventos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ComprarEntradaDTO {

    @NotNull(message = "Debe seleccionar un evento")
    private Long idEvento;

    @NotNull(message = "Debes indicar el numero de entradas")
    @Min(value=1, message = "Minimo 1 entrada")
    private int cantidadEntradas;
    private String zona;

    @NotBlank(message = "EL nombre es obligatorio")
    private String nombreComprador;

    @NotBlank(message = "El email es obligatrio")
    @Email(message = "El email no tiene un formato válido")
    private String emailComprador;

    private double precioUnitario;
    private double precioTotal;

}
