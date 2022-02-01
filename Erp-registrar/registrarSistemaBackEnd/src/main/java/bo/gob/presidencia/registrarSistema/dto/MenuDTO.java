package bo.gob.presidencia.registrarSistema.dto;

import bo.gob.presidencia.registrarSistema.entities.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.Data;

@Data
public class MenuDTO implements Serializable {

    private Long idmenu;
    private String icon;
    private String title;
    private Boolean caret;
    private Boolean estado;
    private String descripcion;
    private Date fecharegistro;
    private List<SubMenu> submenu;
    private Sistema sistema;

    public MenuDTO(Long idmenu, String icon, String title, Boolean caret, Boolean estado, String descripcion, Date fecharegistro) {
        this.idmenu = idmenu;
        this.icon = icon;
        this.title = title;
        this.caret = caret;
        this.estado = estado;
        this.descripcion = descripcion;
        this.fecharegistro = fecharegistro;
    }

    public MenuDTO(Long idmenu, String icon) {
        this.idmenu = idmenu;
        this.icon = icon;
    }
    
    

}
