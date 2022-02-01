package bo.gob.presidencia.correspondencia.entities;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name="documento_externo", schema = "correspondencia")
@Data
public class DocumentoExterno extends Documento{
    
    private String nombreRemitente;
    private String cargoRemitente;
    private String institucion;
}
