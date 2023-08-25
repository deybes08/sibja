package bo.gob.bja.suppv.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
@Table(name = "paquete_migrado", schema = "subsidio")
public class PaqueteMigrado implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paquete_migrado")
    private Long idPaqueteMigrado;
    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;
    @Column(name = "datos_migracion",length = 1000)
    private String datosMigracion;
    
    @JsonIgnoreProperties(value = {"paquete_migrado", "hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_control_subsidio")
    private ControlSubsidio controlSubsidio;

    @PrePersist
    public void prePersist() {
        fechaRegistro = LocalDateTime.now();
    }
}
