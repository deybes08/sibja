package bo.gob.bja.appReloj.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class AsistenciaDto {
    
    private LocalDate fechaSerie;
    private String empCod;
    private String nombreCompleto;
    private LocalDate punchTime;
    private String tipo;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;
    private Integer tolerancia;
    private String entrada;
    private String salida;
    private LocalTime atraso;
    private String observacion;
    private LocalTime ausencia;
    private String justificacion;
    private LocalTime jornada;
}
