package bo.gob.bja.appReloj.entitiesSecondary;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDateTime;

import lombok.Data;

@Data
@Entity
@Table(name = "base_adminlog", schema = "public")
public class BaseAdminLog implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "action")
    private String action;
    @Column(name = "targets")
    private String targets;
    @Column(name = "targets_repr")
    private String targetsRepr;
    @Column(name = "action_status")
    private Integer actionStatus;
    @Column(name = "description")
    private String description; 
    @Column(name = "ip_address")
    private String ipAddress;
    @Column(name = "can_routable")
    private boolean canRoutable;
    @Column(name = "op_time")
    private LocalDateTime opTime;
    @Column(name = "content_type_id")
    private Integer contentTypeId;
    @Column(name = "user_id")
    private Integer userId;
}
