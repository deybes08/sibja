package bo.gob.bja.appeo.entities;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name ="memorandum", schema = "rrhh")
@Data
@Inheritance(strategy = InheritanceType.JOINED)
public class Memorandum implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_memorandum")
    private Long idMemorandum;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "nro_memorandum", nullable = false, length = 100)
    private String nroMemorandum;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "fecha_recepcion")
    private LocalDate fechaRecepcion;
    private String resumen;
}
