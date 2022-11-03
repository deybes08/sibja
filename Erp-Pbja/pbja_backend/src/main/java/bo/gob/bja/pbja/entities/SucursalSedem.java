package bo.gob.bja.pbja.entities;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "sucursal_sedem", schema = "subsidio")
public class SucursalSedem implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sucursal_sedem")
    private Long idSucursalSedem;
    
    @Column(name = "id_gen_ubicacion")
    private Long idGenUbicacion;
    @Column(name = "cod_depto")
    private String codDepto;
    private String departamento;
    @Column(name = "cod_provincia")
    private String codProvincia;
    private String provincia;
    @Column(name = "cod_municipio")
    private String codMunicipio;
    private String municipio;
    @Column(name = "codigo_Punto_Distribucion")
    private String codigoPuntoDistribucion;
    private String nombre;
    private String direccion;
    @Column(length = 20, nullable = true)
    private String lon;
    @Column(length = 20, nullable = true)
    private String lat;

    private Boolean estado;
}
