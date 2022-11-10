package bo.gob.bja.rrhhbackend.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class PermisoHorasDTO {

    private String fecha_solicitud;
    private Integer cantidad_maxima;
    private LocalTime hora_inicio;
    private LocalTime hora_termino;
    private String tipo_permiso;
    private Long id_limite_permitido;

}
