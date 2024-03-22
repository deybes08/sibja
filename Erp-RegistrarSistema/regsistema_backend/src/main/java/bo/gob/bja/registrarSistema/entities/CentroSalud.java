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
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Entity
@Table(name ="centro_salud", schema = "nucleo")
@Data
public class CentroSalud implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_centro_salud")
    private Long idCentroSalud;
    @Column(name = "nombre_centro_salud")
    private String nombreCentroSalud;
    private String codigo;
    private String telefono;
    private String direccion;
    private Boolean estado;
    @Column(length = 20, nullable = true)
    private String latitud;
    @Column(length = 20, nullable = true)
    private String longitud; 
    private String ambito;
    private String tipo;
    private String institucion;
    private String subsector;
    private String nivel;
    

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_municipio")
    private Municipio municipio;
}
