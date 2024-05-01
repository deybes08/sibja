package bo.gob.bja.bancarizacion.entities;

import java.io.Serializable;
import java.time.LocalDate;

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

@Entity
@Table(name = "usuario", schema = "seguridad")
@Data
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idusuario;

    @JsonIgnoreProperties(value = {"usuario", "hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idpersona")
    private Persona persona;

    @Column(unique = true, length = 40)
    private String usuario;
    @Column(length = 70)
    private String clave;
    private Boolean activo;

    private LocalDate fecharegistro;
    
    @PrePersist
    public void prePersist() {
        fecharegistro = LocalDate.now();
    }
}
