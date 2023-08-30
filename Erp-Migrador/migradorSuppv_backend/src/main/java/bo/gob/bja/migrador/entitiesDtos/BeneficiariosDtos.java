package bo.gob.bja.migrador.entitiesDtos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Id;
import javax.persistence.PrePersist;

import bo.gob.bja.migrador.entities.Beneficiario;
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
	private List<Beneficiario> beneficiario;
	
    @PrePersist
    public void prePersist() {
    	beneficiario = new ArrayList<>();
    }
}
