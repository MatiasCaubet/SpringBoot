package com.supermercado.supermercado.DTO;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class DetalleVentaDTO {
    private Long id;
    private String nombre;
    private Integer cantidad;
    private Double precio;
    private Double subtotal;
}
