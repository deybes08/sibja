package bo.gob.bja.appReloj.entitiesThird;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;


@Data
@Entity
@Table(name = "iclock_transaction", schema = "public")
public class IclockTransactionThird implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "emp_code")
    private String empCode;
    @Column(name = "punch_time")
    private LocalDateTime punchTime;
    @Column(name = "punch_state")
    private String punchState;
    @Column(name = "verify_type")
    private Integer verifyType;
    @Column(name = "work_code")
    private String workCode;
    @Column(name = "terminal_sn")
    private String terminalSn;
    @Column(name = "terminal_alias")
    private String terminalAlias;
    @Column(name = "area_alias")
    private String areaAlias;
    @Column(name = "longitude")
    private Integer longitude;
    @Column(name = "latitude")
    private Integer latitude;
    @Column(name = "gps_location")
    private String gpsLocation;
    @Column(name = "mobile")
    private String mobile;
    @Column(name = "source")
    private Integer source;
    @Column(name = "purpose")
    private Integer purpose;
    @Column(name = "crc")
    private String crc;
    @Column(name = "is_attendance")
    private Integer isAttendance;
    @Column(name = "reserved")
    private String reserved;
    @Column(name = "upload_time")
    private LocalDateTime uploadTime;
    @Column(name = "sync_status")
    private Integer syncStatus;
    @Column(name = "sync_time")
    private LocalDateTime syncTime;
    @Column(name = "is_mask")
    private Integer isMask;
    @Column(name = "temperature")
    private Integer temperature;
    @Column(name = "emp_id")
    private Long empId;
    @Column(name = "terminal_id")
    private Integer terminalId;
    @Column(name = "company_code")
    private String companyCode;
    @Column(name = "verificado")
    private Boolean verificado;
}
