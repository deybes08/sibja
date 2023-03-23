package go.gob.presidencia.sai.entities;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Table(name="solicitud_apoyo", schema = "sai")
@Data
public class SolicitudApoyo implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSolicitudApoyo;
    private String descripcion_problema;
    private LocalDateTime fecha_hora_solicitada;
    private LocalDateTime fecha_hora_atendido;
    private LocalDateTime fecha_hora_finalizado;
    private String estado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCondicionLaboral" )
    private CondicionLaboral condicionLaboral;
}
