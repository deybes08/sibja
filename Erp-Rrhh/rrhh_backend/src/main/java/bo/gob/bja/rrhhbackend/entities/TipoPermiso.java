package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "tipo_permiso", schema = "rrhh")
@Data
public class TipoPermiso extends LimitePermitido {

    @Column(name = "tipo_permiso", length = 150, nullable = false)
    private String tipoPermiso;

    @Column(name = "estado")
    private Boolean estado = Boolean.TRUE;

}


