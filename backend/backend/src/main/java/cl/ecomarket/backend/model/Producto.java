package cl.ecomarket.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="productos")


public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
 private Long id;

    private String nombre;
    private String descripcion;
    private Double precio;
    private String categoria;
    private Boolean activo = true;
}
