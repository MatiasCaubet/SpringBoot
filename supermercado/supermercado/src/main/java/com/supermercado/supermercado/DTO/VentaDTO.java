package com.supermercado.supermercado.DTO;


import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaDTO {
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Long sucursalId;

    private List<DetalleVentaDTO> detalleVentas;
    private Double total;
}
