package bo.gob.bja.rrhhbackend.entities;

import java.io.Serializable;
import java.time.LocalDate;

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
@Table(name ="curso", schema = "rrhh")
@Data
public class Curso implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    private Long idCurso;
    @Column(length = 100, nullable = false)
    private String tematica;
    @Column(length = 100,name = "tipo_curso", nullable = false)
    private String tipoCurso;
    @Column(length = 100,name = "tipo_participacion", nullable = false)
    private String tipoParticipacion;
    private String estado;
    @Column(name = "fecha_realizada")
    private LocalDate fechaRealizada;
    @Column(name = "carga_horaria")
    private Integer cargaHoraria;

    @Column(length = 255, name = "ruta_respaldo", nullable = true)
    private String rutaResplado;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_institucion")
    private Institucion institucion;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_parametrica")
	private Modalidad modalidad;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_file_personal")
	private FilePersonal filePersonal;

    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pais")
	private Pais pais;
}
