package bo.gob.bja.rrhhbackend.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "memorandum_designacion", schema = "rrhh")
public class MemorandumDesignacion extends Memorandum{
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_infraestructura")
    private Infraestructura infraestructura;
    @Column(name = "activo")
    private Boolean activo;

    @PrePersist
    public void prePersist() {
        activo = true;
    }
}
