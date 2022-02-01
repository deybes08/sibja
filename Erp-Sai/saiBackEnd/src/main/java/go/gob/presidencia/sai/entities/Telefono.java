package go.gob.presidencia.sai.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name="telefono", schema = "directorio")
@Data
public class Telefono implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTelefono;
    @Column(nullable = false)
    private Integer interno;
    @Column(nullable = false)
    private Integer did;
    @Column(name = "modelo_telefono_ip_soft_phone", nullable = false)
    private Integer modeloTelefonoIpSoftPhone;
    @Column(name = "punto_de_red", length = 15, nullable = false)
    private String puntoDeRed;
    @Column(name = "switch", nullable = false)
    private Integer Switch;
    @Column(nullable = false)
    private Integer puerto;
    @Column(length = 150, nullable = false)
    private String tipo;
    @Column(name = "codigo_activo", nullable = false, length = 20)
    private String codigoActivo;
    @Column(nullable = false)
    private Integer pin;
}
