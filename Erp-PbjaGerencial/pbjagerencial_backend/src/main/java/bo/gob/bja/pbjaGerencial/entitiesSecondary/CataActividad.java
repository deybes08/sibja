package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class CataActividad implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id")
    private Long id;
    @Column(name = "IdSesion")
    private Integer idSesion;
    @Column(name = "FechaRegistro")
    private LocalDateTime FechaRegistro;
    @Column(name = "EstadoRegistro")
    private Integer estadoRegistro;
    @Column(name = "Codigo")
    private Integer codigo;
    @Column(name = "Tipo")
    private String tipo;
    @Column(name = "Descripcion")
    private String descripcion;
    @Column(name = "Orden")
    private Integer orden;

}
