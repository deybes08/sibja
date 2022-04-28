package bo.gob.bja.pbja.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@Entity
public class Provincia implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    private Long Id;
    private String Codigo;
    private String Descripcion;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IdDepartamento")
    private Departamento departamento;
}
