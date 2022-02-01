package bo.gob.presidencia.correspondencia.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name="tipo_documento", schema = "correspondencia")
@Data
public class TipoDocumento implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTipoDocumento;
    @Column(length = 10, nullable = false)
    private String abreviatura;
    @Column(length = 100, nullable = false)
    private String tipo;
    @Column(name = "estado_registro")
    private Boolean estadoRegistro;
    @Column(nullable = false, length = 15)
    private String estado;
}
