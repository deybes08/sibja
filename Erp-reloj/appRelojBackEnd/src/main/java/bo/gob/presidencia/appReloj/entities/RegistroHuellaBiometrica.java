
package bo.gob.presidencia.appReloj.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name = "registro_huella_biometrica", schema = "reloj")
@Data
public class RegistroHuellaBiometrica implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro_huella_biometrica")
    private Long idRegistroHuellaBiometrica;
    @Column(nullable = false)
    private short indice;
    @Column(columnDefinition="TEXT", nullable = false)
    private String huella;
    @Column(name = "lingitud_huella", nullable = false)
    private Integer longitudHuella;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idBiometricaEmpleado")
    private BiometricaEmpleado biometricaEmpleado;
}
