package bo.gob.bja.suppv22.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "producto", schema = "subsidio")
public class Producto implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long idProducto;
    @Column(name = "descripcion_producto")
    private String descripcionProducto;
    private String unidad;
    private Boolean estado;
    @Column(name = "precio_unitario", columnDefinition = "DECIMAL(6,2)")
    private Double precioUnitario;
}
