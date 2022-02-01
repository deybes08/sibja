package bo.gob.presidencia.registrarSistema.entities;

import java.io.Serializable;

import lombok.Data;

/**
 * Mensaje
 */
@Data
public class Mensaje implements Serializable {

    private static final long serialVersionUID = 1L;

    private String texto;
    private Long fecha;
    private String username;
    private String tipo;
    private String color;

}