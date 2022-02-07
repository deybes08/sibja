package bo.gob.presidencia.appReloj.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name = "registro_facial_biometrica", schema = "reloj")
@Data
public class RegistroFacialBiometrica implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRegistroFacialBioLong;
    @Column(name = "longitud_face", nullable = false)
    private Integer longitudFace;
    @Column(columnDefinition="TEXT", nullable = false, length = 500)
    private String face;

    @JsonIgnoreProperties(value={"registroFacialBiometrica", "hibernateLazyInitializer", "handler"}, allowSetters=true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idBiometricaEmpleado")
    private BiometricaEmpleado biometricaEmpleado;
}
