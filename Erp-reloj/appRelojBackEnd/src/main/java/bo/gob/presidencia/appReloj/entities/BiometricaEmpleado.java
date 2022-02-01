package bo.gob.presidencia.appReloj.entities;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name="biometrica_empleado", schema = "reloj")
@Data
public class BiometricaEmpleado implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_biometrica_empleado", nullable = false)
    private Long idBiometricaEmpleado;
    @Column(nullable = false, unique = true)
    private Integer codigo;
    private Integer privilegio;
    private Boolean habilitado;
    private Integer flag;
    private Integer clave;
    @Column(length = 150)
    private String usuario;
      
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona")
    private Empleado empleado;

    @JsonIgnoreProperties(value={"biometricaEmpleado", "hibernateLazyInitializer", "handler"}, allowSetters=true)
	@OneToOne(fetch = FetchType.LAZY, mappedBy = "biometricaEmpleado", cascade = CascadeType.ALL)
    private RegistroFacialBiometrica registroFacialBiometrica;
}
