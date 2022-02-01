package bo.gob.presidencia.registrarSistema.entities;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.Temporal;

import lombok.Data;


@Entity
@Table(name ="submenu", schema = "seguridad")
@Data
public class SubMenu implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idsubmenu;
    private String title;
    private String url;
    private Boolean estado;

    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date fecharegistro;

    @PrePersist
    public void prePersist() {
        fecharegistro = new Date();
    }    
}