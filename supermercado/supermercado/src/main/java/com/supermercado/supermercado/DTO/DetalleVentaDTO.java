package com.supermercado.supermercado.DTO;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class DetalleVentaDTO {
    private Long id;
    private String nombre;
    private int cantidad;
    private double precio;
    private double subtotal;
}
