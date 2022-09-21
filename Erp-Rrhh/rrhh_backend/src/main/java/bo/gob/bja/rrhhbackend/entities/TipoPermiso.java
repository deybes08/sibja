package bo.gob.bja.rrhhbackend.entities;

import lombok.Data;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;

@Entity
@Table(name = "tipo_permiso", schema = "rrhh")
@Data
public class TipoPermiso extends LimitePermitido {

    @Column(name = "tipo_permiso", length = 150, nullable = false)
    private String tipoPermiso;

    @Column(name = "estado")
    private Boolean estado = Boolean.TRUE;

}


