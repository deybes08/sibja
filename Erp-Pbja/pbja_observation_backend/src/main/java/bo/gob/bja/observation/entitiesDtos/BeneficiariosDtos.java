package bo.gob.bja.observation.entitiesDtos;

import java.io.Serializable;

import javax.persistence.Id;
import javax.persistence.PrePersist;

import lombok.Data;

@Data
public class BeneficiariosDtos implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
	private String edadCadena;
    private String origen;
    private String menorDeEdadMensaje;
    private String mensaje;
    private String repetido;
    private String error;
	
    @PrePersist
    public void prePersist() {
    }
}
