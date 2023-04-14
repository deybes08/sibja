package bo.gob.bja.pbjaGerencial.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Activacion implements Serializable{
	
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "IdActivacion")
    private Integer idActivacion ; 
    @Column(name = "FechaRegistro")
	private LocalDateTime fechaRegistro ;
    @Column(name = "FechaDesde")
	private LocalDate fechaDesde ;
    @Column(name = "FechaHasta")
	private LocalDate fechaHasta ;
    @Column(name = "Observaciones")
	private String observaciones ;
    @Column(name = "NumeroActivacionMensual")
	private Integer numeroActivacionMensual ;
    @Column(name = "FechaMigracion")
	private LocalDate fechaMigracion ;
    @Column(name = "MesActivacion")
	private String mesActivacion ;
    @Column(name = "TipoActivacion")
	private String tipoActivacion ;
    @Column(name = "FechaSolicitud")
	private LocalDate fechaSolicitud ;
    @Column(name = "Monto_Total_Solicitado")
	private Double montoTotalSolicitado ;
    @Column(name = "Gestion")
	private String gestion ;
	private String tipo ;
}
