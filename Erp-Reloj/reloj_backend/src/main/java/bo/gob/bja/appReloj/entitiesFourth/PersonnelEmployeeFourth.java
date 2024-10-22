package bo.gob.bja.appReloj.entitiesFourth;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "personnel_employee", schema = "public")
public class PersonnelEmployeeFourth implements Serializable{
    
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "create_time")
    private LocalDateTime createTime;
    @Column(name = "create_user")
    private String createUser;
    @Column(name = "change_time")
    private LocalDateTime changeTime;
    @Column(name = "change_user")
    private String changeUser;
    @Column(name = "status")
    private Integer status;
    @Column(name = "emp_code")
    private String empCode;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "nickname")
    private String nickName;
    @Column(name = "passport")
    private String passport;
    @Column(name = "driver_license_automobile")
    private String driverLicenseAutomobile;
    @Column(name = "driver_license_motorcycle")
    private String driverLicenseMotorcycle;
    @Column(name = "photo")
    private String photo;
    @Column(name = "self_password")
    private String selfPassword;
    @Column(name = "device_password")
    private String devicePassword;
    @Column(name = "dev_privilege")
    private Integer devPrivilege;
    @Column(name = "card_no")
    private String cardNo;
    @Column(name = "acc_group")
    private String accGroup;
    @Column(name = "acc_timezone")
    private String accTimezone;
    @Column(name = "gender")
    private String gender;
    @Column(name = "birthday")
    private LocalDate birthday;
    @Column(name = "address")
    private String address;
    @Column(name = "postcode")
    private String postCode;
    @Column(name = "office_tel")
    private String officeTel;
    @Column(name = "contact_tel")
    private String contactTel;
    @Column(name = "mobile")
    private String mobile;
    @Column(name = "national")
    private String national;
    @Column(name = "religion")
    private String religion;
    @Column(name = "title")
    private String title;
    @Column(name = "enroll_sn")
    private String enrollSn;
    @Column(name = "ssn")
    private String ssn;
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    @Column(name = "hire_date")
    private LocalDate hireDate;
    @Column(name = "verify_mode")
    private Integer verifyMode;
    @Column(name = "city")
    private String city;
    @Column(name = "emp_type")
    private Integer empType;
    @Column(name = "enable_payroll")
    private Boolean enablePayroll;
    @Column(name = "app_status")
    private Integer appStatus;
    @Column(name = "app_role")
    private Integer appRole;
    @Column(name = "email")
    private String email;
    @Column(name = "last_login")
    private LocalDateTime lastLogin;
    @Column(name = "is_active")
    private Boolean isActive;
    @Column(name = "session_key")
    private String sessionKey;
    @Column(name = "login_ip")
    private String loginIp;
    @Column(name = "department_id")
    private Integer departmentId;
    @Column(name = "position_id")
    private Integer positionId;
    @Column(name = "leave_group")
    private Integer leaveGroup;
    @Column(name = "emp_code_digit")
    private Integer empCodeDigit;
    @Column(name = "superior_id")
    private Integer superiorId;
    @Column(name = "company_id")
    private Integer companyId;
    @Column(name = "verificado")
    private Boolean verificado;
}
