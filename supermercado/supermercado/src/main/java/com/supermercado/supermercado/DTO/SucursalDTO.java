package com.supermercado.supermercado.DTO;


import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SucursalDTO {
    private Long ID;
    private String nombre;
    private String direccion;
}
