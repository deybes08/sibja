package bo.gob.presidencia.rrhhbackend.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="vacacion", schema = "rrhh")
@Data
public class Vacacion extends Justificacion{
    
    @Column(name = "saldo_anterior", nullable = false)
    private Integer saldoAnterior;
    @Column(name = "saldo_actual", nullable = false)
    private Integer saldoActual;
}
