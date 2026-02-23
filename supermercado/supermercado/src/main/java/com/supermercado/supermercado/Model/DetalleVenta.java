package com.supermercado.supermercado.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter@Setter
public class DetalleVenta {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private Integer cantidad;
        @ManyToOne (fetch = FetchType.LAZY)
        @JoinColumn(name ="ventaID")
        private Venta venta;
        @ManyToOne (fetch = FetchType.LAZY)
        @JoinColumn(name="productoId")
        private Producto producto;
        private Double precio;

}
