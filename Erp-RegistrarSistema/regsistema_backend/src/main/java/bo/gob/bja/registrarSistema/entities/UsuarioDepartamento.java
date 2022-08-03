package bo.gob.bja.registrarSistema.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name = "usuariodepartamento", schema = "seguridad")
@Data
public class UsuarioDepartamento implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario_departamento")
    private Long idUsuarioDepartamento;   

    @JsonIgnoreProperties(value = {"usuarioDepartamentos","hibernateLazyInitializer", "handler"}, allowSetters = true)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idusuario")
	private Usuario usuario;
    
    @JsonIgnoreProperties(value = {"usuarioDepartamentos","hibernateLazyInitializer", "handler"}, allowSetters = true)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_departamento")
	private Departamento departamento;
    
    @Column(name = "base_trabajo")
	private Boolean baseTrabajo;
	
    @PrePersist
    public void prePersist() {
    	baseTrabajo = Boolean.FALSE;
    }
}
