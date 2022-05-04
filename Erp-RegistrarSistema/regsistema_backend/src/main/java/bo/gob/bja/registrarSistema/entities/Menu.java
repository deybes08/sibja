package bo.gob.bja.registrarSistema.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedNativeQuery;
import javax.persistence.OneToMany;
import javax.persistence.PrePersist;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.Temporal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@NamedNativeQuery(
    name = "listaSubmenu",
    query = "SELECT m.idmenu, m.caret, m.descripcion,  m.estado,  m.fecharegistro,  m.icon,  m.title,  sm.idsubmenu,  sm.fecharegistro, \n" +
    "  sm.icono,  sm.title,  sm.url,  sm.estado,  s.idsistema,  s.access_token_validity_seconds,  s.activo,  s.authorities, \n" +
    "  s.authorized_grant_types,   s.auto_approve,  s.client_id,  s.client_secret,  s.creado_por,  s.descripcion, \n" +
    "  s.fecharegistro,  s.icono,  s.ip_creacion,  s.nombre,  s.refresh_token_validity_seconds,  s.registered_redirect_uri, \n" +
    "  s.resource_ids,   s.scope,  s.scoped,  s.secret_required,  s.sigla \n" +
    "  FROM \n" +
    "  seguridad.usuario, seguridad.usuariopermiso,  seguridad.permiso,  seguridad.permisorol, \n" +
    "  seguridad.rol,  seguridad.rolsubmenu,  seguridad.submenu sm, \n" +
    "  seguridad.menu m,   seguridad.sistema s\n" +
    "  WHERE \n" +
    "  usuario.idusuario = usuariopermiso.idusuario AND\n" +
    "  usuariopermiso.idpermiso = permiso.idpermiso AND\n" +
    "  permiso.idpermiso = permisorol.idpermiso AND\n" +
    "  permisorol.idrol = rol.idrol AND\n" +
    "  rol.idrol = rolsubmenu.idrol AND\n" +
    "  rolsubmenu.idsubmenu = sm.idsubmenu AND\n" +
    "  sm.idmenu = m.idmenu AND\n" +
    "  m.idsistema = s.idsistema AND\n" +
    "  usuario.idusuario = :idusuario AND \n" +
    "  s.sigla = :sigla",
    resultSetMapping = "MenuWithSubmenuMapping"
)

/*@SqlResultSetMapping(
    name = "MenuWithSubmenuMapping",
    entities = {
        @EntityResult(
            entityClass = Menu.class,
            fields = {
                @FieldResult(name = "idmenu", column = "idmenu"),
                @FieldResult(name = "icon", column = "icon"),
                @FieldResult(name = "title", column = "title"),
                @FieldResult(name = "caret", column = "caret"),
                @FieldResult(name = "estado", column = "estado"),
                @FieldResult(name = "descripcion", column = "descripcion"),
                @FieldResult(name = "fecharegistro", column = "fecharegistro"),
            }
        ),
        @EntityResult(
            entityClass = SubMenu.class,
            fields = {
                @FieldResult(name = "idsubmenu", column = "idsubmenu"),
                @FieldResult(name = "title", column = "title"),
                @FieldResult(name = "url", column = "url"),
                @FieldResult(name = "estado", column = "estado"),
                @FieldResult(name = "fecharegistro", column = "fecharegistro"),
                
            }
        ),
        @EntityResult(
            entityClass = Sistema.class,
            fields = {
                @FieldResult(name = "idsistema", column = "idsistema"),
                @FieldResult(name = "nombre", column = "nombre"),
                @FieldResult(name = "descripcion", column = "descripcion"),
                @FieldResult(name = "icono", column = "icono"),
                @FieldResult(name = "activo", column = "activo"),
                @FieldResult(name = "fecharegistro", column = "fecharegistro"),
                @FieldResult(name = "clientSecret", column = "sistemaclientSecret"),
                @FieldResult(name = "resourceIds", column = "resourceIds"),
                @FieldResult(name = "secretRequired", column = "secretRequired"),
                @FieldResult(name = "authorizedGrantTypes", column = "authorizedGrantTypes"),
                @FieldResult(name = "registeredRedirectUri", column = "registeredRedirectUri"),
                @FieldResult(name = "authorities", column = "authorities"),
                @FieldResult(name = "accessTokenValiditySeconds", column = "accessTokenValiditySeconds"),
                @FieldResult(name = "refreshTokenValiditySeconds", column = "refreshTokenValiditySeconds"),
                @FieldResult(name = "autoApprove", column = "autoApprove"),
                @FieldResult(name = "sigla", column = "sigla"),
                @FieldResult(name = "ipCreacion", column = "ipCreacion"),
                @FieldResult(name = "creadoPor", column = "creadoPor"),
                
                
                
            }
        )
         
    }
)*/
@SqlResultSetMapping(
    name = "MenuWithSubmenuMapping",
    entities = {
        @EntityResult( entityClass = Menu.class),
        @EntityResult( entityClass = SubMenu.class),
        @EntityResult( entityClass = Sistema.class)
    }
)
@Entity
@Table(name ="menu", schema = "seguridad")
@Data
public class Menu implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmenu;
    @Column(nullable = false, length = 30)
    private String icon;
    @Column(nullable = false, length = 30)
    private String title;
    private Boolean caret;
    private Boolean estado;

    private String descripcion;
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date fecharegistro;

    @JsonIgnoreProperties(value={"hibernateLazyInitializer", "handler"}, allowSetters=true)
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "idmenu")
    private List<SubMenu> submenu;
    
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idsistema")
    private Sistema sistema;

    @PrePersist
    public void prePersist() {
        fecharegistro = new Date();
        this.submenu = new ArrayList<>(); 
    }
}