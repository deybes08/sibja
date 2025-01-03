package bo.gob.bja.appReloj.controllers;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.appReloj.dto.AsistenciaDto;
import bo.gob.bja.appReloj.entitiesFifth.IclockTransactionFifth;
import bo.gob.bja.appReloj.entitiesFifth.PersonnelEmployeeFifth;
import bo.gob.bja.appReloj.entitiesFourth.IclockTransactionFourth;
import bo.gob.bja.appReloj.entitiesFourth.PersonnelEmployeeFourth;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransaction;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionCB;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionScp;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionSp;
import bo.gob.bja.appReloj.entitiesSecondary.IclockTransactionTO;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeCB;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeScP;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeSp;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeTO;
import bo.gob.bja.appReloj.entitiesSixth.IclockTransactionSixth;
import bo.gob.bja.appReloj.entitiesSixth.PersonnelEmployeeSixth;
import bo.gob.bja.appReloj.entitiesThird.IclockTransactionThird;
import bo.gob.bja.appReloj.entitiesThird.PersonnelEmployeeThird;
import bo.gob.bja.appReloj.implement.IclockTransactionFifthServiceImp;
import bo.gob.bja.appReloj.implement.IclockTransactionFourthServiceImp;
import bo.gob.bja.appReloj.implement.IclockTransactionSixthServiceImp;
import bo.gob.bja.appReloj.services.IIclockTransactionCBService;
import bo.gob.bja.appReloj.services.IIclockTransactionScPService;
import bo.gob.bja.appReloj.services.IIclockTransactionService;
import bo.gob.bja.appReloj.services.IIclockTransactionSpService;
import bo.gob.bja.appReloj.services.IIclockTransactionTOService;
import bo.gob.bja.appReloj.services.IIclockTransactionThirdService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeCBService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeFifthService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeFourthService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeScPService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSixthService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSpService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeTOService;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeThirdService;

@RestController
@RequestMapping("/api")
public class IclockTransactionRestCtrl {
    
    @Autowired
    private IIclockTransactionService iclockTransationService;

    @Autowired
    private IIclockTransactionThirdService iclockTransationThirdService;

    @Autowired
    private IPersonnelEmployeeThirdService personnelEmployeeThirdService;
    
    @Autowired
    private IPersonnelEmployeeSpService personnelEmployeeSpService;

    @Autowired
    private IIclockTransactionSpService iclockTransationSpService;

    @Autowired
    private IPersonnelEmployeeFourthService personnelEmployeeFourthService;

    @Autowired
    private IclockTransactionFourthServiceImp iclockTransactionFourthService;

    @Autowired
    private IPersonnelEmployeeSixthService personnelEmployeeSixthService;

    @Autowired
    private IclockTransactionSixthServiceImp iclockTransactionSixthService;

    @Autowired
    private IPersonnelEmployeeFifthService personnelEmployeeFifthService;

    @Autowired
    private IclockTransactionFifthServiceImp iclockTransactionFifthService;

    @Autowired
    private IPersonnelEmployeeScPService personnelEmployeeScPService;

    @Autowired
    private IIclockTransactionScPService iclockTransactionScPService;

    @Autowired
    private IPersonnelEmployeeCBService personnelEmployeeCBService;

    @Autowired
    private IIclockTransactionCBService iclockTransactionCBService;

    @Autowired
    private IPersonnelEmployeeTOService personnelEmployeeTOService;

    @Autowired
    private IIclockTransactionTOService iclockTransactionTOService;
    
    @GetMapping("/iclockTransaction/{codEmp}/{fechaInicio}/{fechaFin}")
    public List<IclockTransaction> marcados(@PathVariable String codEmp, @PathVariable String fechaInicio, @PathVariable String fechaFin){
        return iclockTransationService.listaMarcadosByPersonaAndFecha(codEmp, LocalDate.parse(fechaInicio), LocalDate.parse(fechaFin));
    }

    @GetMapping("/iclockTransaction/asistenciaProcesada/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public List<AsistenciaDto> asistenciaProcesada(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransationService.listaAsistenciaByEmpleado(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/iclockTransaction/asistenciaProcesadaSp/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public List<AsistenciaDto> asistenciaProcesadaSp(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransationSpService.listaAsistenciaByEmpleado(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/iclockTransaction/asistenciaProcesadaScP/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public List<AsistenciaDto> asistenciaProcesadaScP(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionScPService.listaAsistenciaByEmpleado(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/iclockTransaction/asistenciaProcesadaCB/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public List<AsistenciaDto> asistenciaProcesadaCB(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionCBService.listaAsistenciaByEmpleado(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/iclockTransaction/asistenciaProcesadaTO/{fechaInicioParametro}/{fechaFinParametro}/{codEmpParametro}")
    public List<AsistenciaDto> asistenciaProcesadaTO(@PathVariable String fechaInicioParametro, @PathVariable String fechaFinParametro, @PathVariable String codEmpParametro){
        return iclockTransactionTOService.listaAsistenciaByEmpleado(LocalDate.parse(fechaInicioParametro), LocalDate.parse(fechaFinParametro), codEmpParametro);
    }

    @GetMapping("/iclockTransaction/sucrePotosiPersonnel")
    public List<PersonnelEmployeeThird> listaPersonalSinValidar(){
        return personnelEmployeeThirdService.listaPersonalSinValidar();
    }

    @GetMapping("/iclockTransaction/sucrePotosi")
    public List<IclockTransactionThird> marcadosNoValidados(){
        return iclockTransationThirdService.listaMarcadosSinVeririvar();
    }
    
    @GetMapping("/iclockTransaction/santaCruzPandoPersonnel")
    public List<PersonnelEmployeeFourth> listaPersonalSinValidarScP(){
        return personnelEmployeeFourthService.listaPersonalSinValidar();
    }

    @GetMapping("/iclockTransaction/santaCruzPando")
    public List<IclockTransactionFourth> marcadosNoValidadosScP(){
        return iclockTransactionFourthService.listaMarcadosSinVeririvar();
    }

    @GetMapping("/iclockTransaction/cochabambaBeniPersonnel")
    public List<PersonnelEmployeeFifth> listaPersonalSinValidarCB(){
        return personnelEmployeeFifthService.listaPersonalSinValidar();
    }

    @GetMapping("/iclockTransaction/cochabambaBeni")
    public List<IclockTransactionFifth> marcadosNoValidadosCB(){
        return iclockTransactionFifthService.listaMarcadosSinVeririvar();
    }

    @GetMapping("/iclockTransaction/tarijaOruroPersonnel")
    public List<PersonnelEmployeeSixth> listaPersonalSinValidarTO(){
        return personnelEmployeeSixthService.listaPersonalSinValidar();
    }
    
    @GetMapping("/iclockTransaction/tarijaOruro")
    public List<IclockTransactionSixth> marcadosNoValidadosTO(){
        return iclockTransactionSixthService.listaMarcadosSinVeririvar();
    }

    @GetMapping("/iclockTransaction/sincronizarPs")
    public ResponseEntity<?> sincronizarPotosiSucre(){
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<PersonnelEmployeeThird> personasSinVerificar = personnelEmployeeThirdService.listaPersonalSinValidar();
            List<IclockTransactionThird> marcadosSinVerificar = iclockTransationThirdService.listaMarcadosSinVeririvar();

            if(personasSinVerificar.isEmpty() && marcadosSinVerificar.isEmpty()) {
                response.put("mensaje", "No existen registros que sincronizar");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            } 

            if(!personasSinVerificar.isEmpty()) {
                for (PersonnelEmployeeThird personnelEmployeeThird : personasSinVerificar) {
                    PersonnelEmployeeSp persona = new PersonnelEmployeeSp();
        
                    persona.setId(personnelEmployeeThird.getId());
                    persona.setCreateTime(personnelEmployeeThird.getCreateTime());
                    persona.setCreateUser(personnelEmployeeThird.getCreateUser());
                    persona.setChangeTime(personnelEmployeeThird.getChangeTime());
                    persona.setChangeUser(personnelEmployeeThird.getChangeUser());
                    persona.setStatus(personnelEmployeeThird.getStatus());
                    persona.setEmpCode(personnelEmployeeThird.getEmpCode());
                    persona.setFirstName(personnelEmployeeThird.getFirstName());    
                    persona.setLastName(personnelEmployeeThird.getLastName());
                    persona.setNickName(personnelEmployeeThird.getNickName());
                    persona.setPassport(personnelEmployeeThird.getPassport());
                    persona.setDriverLicenseAutomobile(personnelEmployeeThird.getDriverLicenseAutomobile());
                    persona.setDriverLicenseMotorcycle(personnelEmployeeThird.getDriverLicenseMotorcycle());
                    persona.setPhoto(personnelEmployeeThird.getPhoto());
                    persona.setSelfPassword(personnelEmployeeThird.getSelfPassword());
                    persona.setDevicePassword(personnelEmployeeThird.getDevicePassword());
                    persona.setDevPrivilege(personnelEmployeeThird.getDevPrivilege());
                    persona.setCardNo(personnelEmployeeThird.getCardNo());
                    persona.setAccGroup(personnelEmployeeThird.getAccGroup());
                    persona.setAccTimezone(personnelEmployeeThird.getAccTimezone());
                    persona.setGender(personnelEmployeeThird.getGender());
                    persona.setBirthday(personnelEmployeeThird.getBirthday());
                    persona.setAddress(personnelEmployeeThird.getAddress());
                    persona.setPostCode(personnelEmployeeThird.getPostCode());
                    persona.setOfficeTel(personnelEmployeeThird.getOfficeTel());
                    persona.setContactTel(personnelEmployeeThird.getContactTel());
                    persona.setMobile(personnelEmployeeThird.getMobile());
                    persona.setNational(personnelEmployeeThird.getNational());
                    persona.setReligion(personnelEmployeeThird.getReligion());
                    persona.setTitle(personnelEmployeeThird.getTitle());
                    persona.setEnrollSn(personnelEmployeeThird.getEnrollSn());
                    persona.setSsn(personnelEmployeeThird.getSsn());
                    persona.setUpdateTime(personnelEmployeeThird.getUpdateTime());
                    persona.setHireDate(personnelEmployeeThird.getHireDate());
                    persona.setVerifyMode(personnelEmployeeThird.getVerifyMode());
                    persona.setCity(personnelEmployeeThird.getCity());
                    persona.setEmpType(personnelEmployeeThird.getEmpType());
                    persona.setEnablePayroll(personnelEmployeeThird.getEnablePayroll());
                    persona.setAppStatus(personnelEmployeeThird.getAppStatus());
                    persona.setAppRole(personnelEmployeeThird.getAppRole());
                    persona.setEmail(personnelEmployeeThird.getEmail());
                    persona.setLastLogin(personnelEmployeeThird.getLastLogin());
                    persona.setIsActive(personnelEmployeeThird.getIsActive());
                    persona.setSessionKey(personnelEmployeeThird.getSessionKey());
                    persona.setLoginIp(personnelEmployeeThird.getLoginIp());
                    persona.setDepartmentId(personnelEmployeeThird.getDepartmentId());
                    persona.setPositionId(personnelEmployeeThird.getPositionId());
                    persona.setLeaveGroup(personnelEmployeeThird.getLeaveGroup());
                    persona.setEmpCodeDigit(personnelEmployeeThird.getEmpCodeDigit());
                    persona.setSuperiorId(personnelEmployeeThird.getSuperiorId());
                    persona.setCompanyId(personnelEmployeeThird.getCompanyId());
    
                    personnelEmployeeSpService.save(persona);
    
                    personnelEmployeeThird.setVerificado(true);
                    personnelEmployeeThirdService.save(personnelEmployeeThird);
                }    
            }

            if(!marcadosSinVerificar.isEmpty()) {

                for (IclockTransactionThird iclockTransactionThird : marcadosSinVerificar) {
                    
                    IclockTransactionSp marcado = new IclockTransactionSp();

                    marcado.setId(iclockTransactionThird.getId());
                    marcado.setEmpCode(iclockTransactionThird.getEmpCode());
                    marcado.setPunchTime(iclockTransactionThird.getPunchTime());
                    marcado.setPunchState(iclockTransactionThird.getPunchState());
                    marcado.setVerifyType(iclockTransactionThird.getVerifyType());
                    marcado.setWorkCode(iclockTransactionThird.getWorkCode());
                    marcado.setTerminalSn(iclockTransactionThird.getTerminalSn());
                    marcado.setTerminalAlias(iclockTransactionThird.getTerminalAlias());
                    marcado.setAreaAlias(iclockTransactionThird.getAreaAlias());
                    marcado.setLongitude(iclockTransactionThird.getLongitude());
                    marcado.setLatitude(iclockTransactionThird.getLatitude());
                    marcado.setGpsLocation(iclockTransactionThird.getGpsLocation());
                    marcado.setMobile(iclockTransactionThird.getMobile());
                    marcado.setSource(iclockTransactionThird.getSource());
                    marcado.setPurpose(iclockTransactionThird.getPurpose());
                    marcado.setCrc(iclockTransactionThird.getCrc());
                    marcado.setIsAttendance(iclockTransactionThird.getIsAttendance());
                    marcado.setReserved(iclockTransactionThird.getReserved());
                    marcado.setUploadTime(iclockTransactionThird.getUploadTime());
                    marcado.setSyncStatus(iclockTransactionThird.getSyncStatus());
                    marcado.setSyncTime(iclockTransactionThird.getSyncTime());
                    marcado.setIsMask(iclockTransactionThird.getIsMask());
                    marcado.setTemperature(iclockTransactionThird.getTemperature());
                    marcado.setEmpId(iclockTransactionThird.getEmpId());
                    marcado.setTerminalId(iclockTransactionThird.getTerminalId());
                    marcado.setCompanyCode(iclockTransactionThird.getCompanyCode());

                    iclockTransationSpService.save(marcado);

                    iclockTransactionThird.setVerificado(true);
                    iclockTransationThirdService.save(iclockTransactionThird);
                }
            }

            response.put("mensaje", "Los datos se han sincronizado correctamente");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
                
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/iclockTransaction/sincronizarScP")
    public ResponseEntity<?> sincronizarSantaCruzPando(){
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<PersonnelEmployeeFourth> personasSinVerificar = personnelEmployeeFourthService.listaPersonalSinValidar();
            List<IclockTransactionFourth> marcadosSinVerificar = iclockTransactionFourthService.listaMarcadosSinVeririvar();

            if(personasSinVerificar.isEmpty() && marcadosSinVerificar.isEmpty()) {
                response.put("mensaje", "No existen registros que sincronizar");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            } 

            if(!personasSinVerificar.isEmpty()) {
                for (PersonnelEmployeeFourth personnelEmployeeFourth : personasSinVerificar) {
                    PersonnelEmployeeScP persona = new PersonnelEmployeeScP();
        
                    persona.setId(personnelEmployeeFourth.getId());
                    persona.setCreateTime(personnelEmployeeFourth.getCreateTime());
                    persona.setCreateUser(personnelEmployeeFourth.getCreateUser());
                    persona.setChangeTime(personnelEmployeeFourth.getChangeTime());
                    persona.setChangeUser(personnelEmployeeFourth.getChangeUser());
                    persona.setStatus(personnelEmployeeFourth.getStatus());
                    persona.setEmpCode(personnelEmployeeFourth.getEmpCode());
                    persona.setFirstName(personnelEmployeeFourth.getFirstName());    
                    persona.setLastName(personnelEmployeeFourth.getLastName());
                    persona.setNickName(personnelEmployeeFourth.getNickName());
                    persona.setPassport(personnelEmployeeFourth.getPassport());
                    persona.setDriverLicenseAutomobile(personnelEmployeeFourth.getDriverLicenseAutomobile());
                    persona.setDriverLicenseMotorcycle(personnelEmployeeFourth.getDriverLicenseMotorcycle());
                    persona.setPhoto(personnelEmployeeFourth.getPhoto());
                    persona.setSelfPassword(personnelEmployeeFourth.getSelfPassword());
                    persona.setDevicePassword(personnelEmployeeFourth.getDevicePassword());
                    persona.setDevPrivilege(personnelEmployeeFourth.getDevPrivilege());
                    persona.setCardNo(personnelEmployeeFourth.getCardNo());
                    persona.setAccGroup(personnelEmployeeFourth.getAccGroup());
                    persona.setAccTimezone(personnelEmployeeFourth.getAccTimezone());
                    persona.setGender(personnelEmployeeFourth.getGender());
                    persona.setBirthday(personnelEmployeeFourth.getBirthday());
                    persona.setAddress(personnelEmployeeFourth.getAddress());
                    persona.setPostCode(personnelEmployeeFourth.getPostCode());
                    persona.setOfficeTel(personnelEmployeeFourth.getOfficeTel());
                    persona.setContactTel(personnelEmployeeFourth.getContactTel());
                    persona.setMobile(personnelEmployeeFourth.getMobile());
                    persona.setNational(personnelEmployeeFourth.getNational());
                    persona.setReligion(personnelEmployeeFourth.getReligion());
                    persona.setTitle(personnelEmployeeFourth.getTitle());
                    persona.setEnrollSn(personnelEmployeeFourth.getEnrollSn());
                    persona.setSsn(personnelEmployeeFourth.getSsn());
                    persona.setUpdateTime(personnelEmployeeFourth.getUpdateTime());
                    persona.setHireDate(personnelEmployeeFourth.getHireDate());
                    persona.setVerifyMode(personnelEmployeeFourth.getVerifyMode());
                    persona.setCity(personnelEmployeeFourth.getCity());
                    persona.setEmpType(personnelEmployeeFourth.getEmpType());
                    persona.setEnablePayroll(personnelEmployeeFourth.getEnablePayroll());
                    persona.setAppStatus(personnelEmployeeFourth.getAppStatus());
                    persona.setAppRole(personnelEmployeeFourth.getAppRole());
                    persona.setEmail(personnelEmployeeFourth.getEmail());
                    persona.setLastLogin(personnelEmployeeFourth.getLastLogin());
                    persona.setIsActive(personnelEmployeeFourth.getIsActive());
                    persona.setSessionKey(personnelEmployeeFourth.getSessionKey());
                    persona.setLoginIp(personnelEmployeeFourth.getLoginIp());
                    persona.setDepartmentId(personnelEmployeeFourth.getDepartmentId());
                    persona.setPositionId(personnelEmployeeFourth.getPositionId());
                    persona.setLeaveGroup(personnelEmployeeFourth.getLeaveGroup());
                    persona.setEmpCodeDigit(personnelEmployeeFourth.getEmpCodeDigit());
                    persona.setSuperiorId(personnelEmployeeFourth.getSuperiorId());
                    persona.setCompanyId(personnelEmployeeFourth.getCompanyId());
    
                    personnelEmployeeScPService.save(persona);
    
                    personnelEmployeeFourth.setVerificado(true);
                    personnelEmployeeFourthService.save(personnelEmployeeFourth);
                }    
            }

            if(!marcadosSinVerificar.isEmpty()) {

                for (IclockTransactionFourth iclockTransactionFourth : marcadosSinVerificar) {
                    
                    IclockTransactionScp marcado = new IclockTransactionScp();

                    marcado.setId(iclockTransactionFourth.getId());
                    marcado.setEmpCode(iclockTransactionFourth.getEmpCode());
                    marcado.setPunchTime(iclockTransactionFourth.getPunchTime());
                    marcado.setPunchState(iclockTransactionFourth.getPunchState());
                    marcado.setVerifyType(iclockTransactionFourth.getVerifyType());
                    marcado.setWorkCode(iclockTransactionFourth.getWorkCode());
                    marcado.setTerminalSn(iclockTransactionFourth.getTerminalSn());
                    marcado.setTerminalAlias(iclockTransactionFourth.getTerminalAlias());
                    marcado.setAreaAlias(iclockTransactionFourth.getAreaAlias());
                    marcado.setLongitude(iclockTransactionFourth.getLongitude());
                    marcado.setLatitude(iclockTransactionFourth.getLatitude());
                    marcado.setGpsLocation(iclockTransactionFourth.getGpsLocation());
                    marcado.setMobile(iclockTransactionFourth.getMobile());
                    marcado.setSource(iclockTransactionFourth.getSource());
                    marcado.setPurpose(iclockTransactionFourth.getPurpose());
                    marcado.setCrc(iclockTransactionFourth.getCrc());
                    marcado.setIsAttendance(iclockTransactionFourth.getIsAttendance());
                    marcado.setReserved(iclockTransactionFourth.getReserved());
                    marcado.setUploadTime(iclockTransactionFourth.getUploadTime());
                    marcado.setSyncStatus(iclockTransactionFourth.getSyncStatus());
                    marcado.setSyncTime(iclockTransactionFourth.getSyncTime());
                    marcado.setIsMask(iclockTransactionFourth.getIsMask());
                    marcado.setTemperature(iclockTransactionFourth.getTemperature());
                    marcado.setEmpId(iclockTransactionFourth.getEmpId());
                    marcado.setTerminalId(iclockTransactionFourth.getTerminalId());
                    marcado.setCompanyCode(iclockTransactionFourth.getCompanyCode());

                    iclockTransactionScPService.save(marcado);

                    iclockTransactionFourth.setVerificado(true);
                    iclockTransactionFourthService.save(iclockTransactionFourth);
                }
            }

            response.put("mensaje", "Los datos se han sincronizado correctamente");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
                
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/iclockTransaction/sincronizarCB")
    public ResponseEntity<?> sincronizarCochabambaBeni(){
    
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<PersonnelEmployeeFifth> personasSinVerificar = personnelEmployeeFifthService.listaPersonalSinValidar();
            List<IclockTransactionFifth> marcadosSinVerificar = iclockTransactionFifthService.listaMarcadosSinVeririvar();

            if(personasSinVerificar.isEmpty() && marcadosSinVerificar.isEmpty()) {
                response.put("mensaje", "No existen registros que sincronizar");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            } 

            if(!personasSinVerificar.isEmpty()) {
                for (PersonnelEmployeeFifth personnelEmployeeFifth : personasSinVerificar) {
                    PersonnelEmployeeCB persona = new PersonnelEmployeeCB();
        
                    persona.setId(personnelEmployeeFifth.getId());
                    persona.setCreateTime(personnelEmployeeFifth.getCreateTime());
                    persona.setCreateUser(personnelEmployeeFifth.getCreateUser());
                    persona.setChangeTime(personnelEmployeeFifth.getChangeTime());
                    persona.setChangeUser(personnelEmployeeFifth.getChangeUser());
                    persona.setStatus(personnelEmployeeFifth.getStatus());
                    persona.setEmpCode(personnelEmployeeFifth.getEmpCode());
                    persona.setFirstName(personnelEmployeeFifth.getFirstName());    
                    persona.setLastName(personnelEmployeeFifth.getLastName());
                    persona.setNickName(personnelEmployeeFifth.getNickName());
                    persona.setPassport(personnelEmployeeFifth.getPassport());
                    persona.setDriverLicenseAutomobile(personnelEmployeeFifth.getDriverLicenseAutomobile());
                    persona.setDriverLicenseMotorcycle(personnelEmployeeFifth.getDriverLicenseMotorcycle());
                    persona.setPhoto(personnelEmployeeFifth.getPhoto());
                    persona.setSelfPassword(personnelEmployeeFifth.getSelfPassword());
                    persona.setDevicePassword(personnelEmployeeFifth.getDevicePassword());
                    persona.setDevPrivilege(personnelEmployeeFifth.getDevPrivilege());
                    persona.setCardNo(personnelEmployeeFifth.getCardNo());
                    persona.setAccGroup(personnelEmployeeFifth.getAccGroup());
                    persona.setAccTimezone(personnelEmployeeFifth.getAccTimezone());
                    persona.setGender(personnelEmployeeFifth.getGender());
                    persona.setBirthday(personnelEmployeeFifth.getBirthday());
                    persona.setAddress(personnelEmployeeFifth.getAddress());
                    persona.setPostCode(personnelEmployeeFifth.getPostCode());
                    persona.setOfficeTel(personnelEmployeeFifth.getOfficeTel());
                    persona.setContactTel(personnelEmployeeFifth.getContactTel());
                    persona.setMobile(personnelEmployeeFifth.getMobile());
                    persona.setNational(personnelEmployeeFifth.getNational());
                    persona.setReligion(personnelEmployeeFifth.getReligion());
                    persona.setTitle(personnelEmployeeFifth.getTitle());
                    persona.setEnrollSn(personnelEmployeeFifth.getEnrollSn());
                    persona.setSsn(personnelEmployeeFifth.getSsn());
                    persona.setUpdateTime(personnelEmployeeFifth.getUpdateTime());
                    persona.setHireDate(personnelEmployeeFifth.getHireDate());
                    persona.setVerifyMode(personnelEmployeeFifth.getVerifyMode());
                    persona.setCity(personnelEmployeeFifth.getCity());
                    persona.setEmpType(personnelEmployeeFifth.getEmpType());
                    persona.setEnablePayroll(personnelEmployeeFifth.getEnablePayroll());
                    persona.setAppStatus(personnelEmployeeFifth.getAppStatus());
                    persona.setAppRole(personnelEmployeeFifth.getAppRole());
                    persona.setEmail(personnelEmployeeFifth.getEmail());
                    persona.setLastLogin(personnelEmployeeFifth.getLastLogin());
                    persona.setIsActive(personnelEmployeeFifth.getIsActive());
                    persona.setSessionKey(personnelEmployeeFifth.getSessionKey());
                    persona.setLoginIp(personnelEmployeeFifth.getLoginIp());
                    persona.setDepartmentId(personnelEmployeeFifth.getDepartmentId());
                    persona.setPositionId(personnelEmployeeFifth.getPositionId());
                    persona.setLeaveGroup(personnelEmployeeFifth.getLeaveGroup());
                    persona.setEmpCodeDigit(personnelEmployeeFifth.getEmpCodeDigit());
                    persona.setSuperiorId(personnelEmployeeFifth.getSuperiorId());
                    persona.setCompanyId(personnelEmployeeFifth.getCompanyId());
    
                    personnelEmployeeCBService.save(persona);
    
                    personnelEmployeeFifth.setVerificado(true);
                    personnelEmployeeFifthService.save(personnelEmployeeFifth);
                }    
            }

            if(!marcadosSinVerificar.isEmpty()) {

                for (IclockTransactionFifth iclockTransactionFifth : marcadosSinVerificar) {
                    
                    IclockTransactionCB marcado = new IclockTransactionCB();

                    marcado.setId(iclockTransactionFifth.getId());
                    marcado.setEmpCode(iclockTransactionFifth.getEmpCode());
                    marcado.setPunchTime(iclockTransactionFifth.getPunchTime());
                    marcado.setPunchState(iclockTransactionFifth.getPunchState());
                    marcado.setVerifyType(iclockTransactionFifth.getVerifyType());
                    marcado.setWorkCode(iclockTransactionFifth.getWorkCode());
                    marcado.setTerminalSn(iclockTransactionFifth.getTerminalSn());
                    marcado.setTerminalAlias(iclockTransactionFifth.getTerminalAlias());
                    marcado.setAreaAlias(iclockTransactionFifth.getAreaAlias());
                    marcado.setLongitude(iclockTransactionFifth.getLongitude());
                    marcado.setLatitude(iclockTransactionFifth.getLatitude());
                    marcado.setGpsLocation(iclockTransactionFifth.getGpsLocation());
                    marcado.setMobile(iclockTransactionFifth.getMobile());
                    marcado.setSource(iclockTransactionFifth.getSource());
                    marcado.setPurpose(iclockTransactionFifth.getPurpose());
                    marcado.setCrc(iclockTransactionFifth.getCrc());
                    marcado.setIsAttendance(iclockTransactionFifth.getIsAttendance());
                    marcado.setReserved(iclockTransactionFifth.getReserved());
                    marcado.setUploadTime(iclockTransactionFifth.getUploadTime());
                    marcado.setSyncStatus(iclockTransactionFifth.getSyncStatus());
                    marcado.setSyncTime(iclockTransactionFifth.getSyncTime());
                    marcado.setIsMask(iclockTransactionFifth.getIsMask());
                    marcado.setTemperature(iclockTransactionFifth.getTemperature());
                    marcado.setEmpId(iclockTransactionFifth.getEmpId());
                    marcado.setTerminalId(iclockTransactionFifth.getTerminalId());
                    marcado.setCompanyCode(iclockTransactionFifth.getCompanyCode());

                    iclockTransactionCBService.save(marcado);

                    iclockTransactionFifth.setVerificado(true);
                    iclockTransactionFifthService.save(iclockTransactionFifth);
                }
            }

            response.put("mensaje", "Los datos se han sincronizado correctamente");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
                
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/iclockTransaction/sincronizarTO")
    public ResponseEntity<?> sincronizarTarijaOruro(){
    
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<PersonnelEmployeeSixth> personasSinVerificar = personnelEmployeeSixthService.listaPersonalSinValidar();
            List<IclockTransactionSixth> marcadosSinVerificar = iclockTransactionSixthService.listaMarcadosSinVeririvar();

            if(personasSinVerificar.isEmpty() && marcadosSinVerificar.isEmpty()) {
                response.put("mensaje", "No existen registros que sincronizar");
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
            } 

            if(!personasSinVerificar.isEmpty()) {
                for (PersonnelEmployeeSixth personnelEmployeeSixth : personasSinVerificar) {
                    PersonnelEmployeeTO persona = new PersonnelEmployeeTO();
        
                    persona.setId(personnelEmployeeSixth.getId());
                    persona.setCreateTime(personnelEmployeeSixth.getCreateTime());
                    persona.setCreateUser(personnelEmployeeSixth.getCreateUser());
                    persona.setChangeTime(personnelEmployeeSixth.getChangeTime());
                    persona.setChangeUser(personnelEmployeeSixth.getChangeUser());
                    persona.setStatus(personnelEmployeeSixth.getStatus());
                    persona.setEmpCode(personnelEmployeeSixth.getEmpCode());
                    persona.setFirstName(personnelEmployeeSixth.getFirstName());    
                    persona.setLastName(personnelEmployeeSixth.getLastName());
                    persona.setNickName(personnelEmployeeSixth.getNickName());
                    persona.setPassport(personnelEmployeeSixth.getPassport());
                    persona.setDriverLicenseAutomobile(personnelEmployeeSixth.getDriverLicenseAutomobile());
                    persona.setDriverLicenseMotorcycle(personnelEmployeeSixth.getDriverLicenseMotorcycle());
                    persona.setPhoto(personnelEmployeeSixth.getPhoto());
                    persona.setSelfPassword(personnelEmployeeSixth.getSelfPassword());
                    persona.setDevicePassword(personnelEmployeeSixth.getDevicePassword());
                    persona.setDevPrivilege(personnelEmployeeSixth.getDevPrivilege());
                    persona.setCardNo(personnelEmployeeSixth.getCardNo());
                    persona.setAccGroup(personnelEmployeeSixth.getAccGroup());
                    persona.setAccTimezone(personnelEmployeeSixth.getAccTimezone());
                    persona.setGender(personnelEmployeeSixth.getGender());
                    persona.setBirthday(personnelEmployeeSixth.getBirthday());
                    persona.setAddress(personnelEmployeeSixth.getAddress());
                    persona.setPostCode(personnelEmployeeSixth.getPostCode());
                    persona.setOfficeTel(personnelEmployeeSixth.getOfficeTel());
                    persona.setContactTel(personnelEmployeeSixth.getContactTel());
                    persona.setMobile(personnelEmployeeSixth.getMobile());
                    persona.setNational(personnelEmployeeSixth.getNational());
                    persona.setReligion(personnelEmployeeSixth.getReligion());
                    persona.setTitle(personnelEmployeeSixth.getTitle());
                    persona.setEnrollSn(personnelEmployeeSixth.getEnrollSn());
                    persona.setSsn(personnelEmployeeSixth.getSsn());
                    persona.setUpdateTime(personnelEmployeeSixth.getUpdateTime());
                    persona.setHireDate(personnelEmployeeSixth.getHireDate());
                    persona.setVerifyMode(personnelEmployeeSixth.getVerifyMode());
                    persona.setCity(personnelEmployeeSixth.getCity());
                    persona.setEmpType(personnelEmployeeSixth.getEmpType());
                    persona.setEnablePayroll(personnelEmployeeSixth.getEnablePayroll());
                    persona.setAppStatus(personnelEmployeeSixth.getAppStatus());
                    persona.setAppRole(personnelEmployeeSixth.getAppRole());
                    persona.setEmail(personnelEmployeeSixth.getEmail());
                    persona.setLastLogin(personnelEmployeeSixth.getLastLogin());
                    persona.setIsActive(personnelEmployeeSixth.getIsActive());
                    persona.setSessionKey(personnelEmployeeSixth.getSessionKey());
                    persona.setLoginIp(personnelEmployeeSixth.getLoginIp());
                    persona.setDepartmentId(personnelEmployeeSixth.getDepartmentId());
                    persona.setPositionId(personnelEmployeeSixth.getPositionId());
                    persona.setLeaveGroup(personnelEmployeeSixth.getLeaveGroup());
                    persona.setEmpCodeDigit(personnelEmployeeSixth.getEmpCodeDigit());
                    persona.setSuperiorId(personnelEmployeeSixth.getSuperiorId());
                    persona.setCompanyId(personnelEmployeeSixth.getCompanyId());
    
                    personnelEmployeeTOService.save(persona);
    
                    personnelEmployeeSixth.setVerificado(true);
                    personnelEmployeeSixthService.save(personnelEmployeeSixth);
                }    
            }

            if(!marcadosSinVerificar.isEmpty()) {

                for (IclockTransactionSixth iclockTransactionSixth : marcadosSinVerificar) {
                    
                    IclockTransactionTO marcado = new IclockTransactionTO();

                    marcado.setId(iclockTransactionSixth.getId());
                    marcado.setEmpCode(iclockTransactionSixth.getEmpCode());
                    marcado.setPunchTime(iclockTransactionSixth.getPunchTime());
                    marcado.setPunchState(iclockTransactionSixth.getPunchState());
                    marcado.setVerifyType(iclockTransactionSixth.getVerifyType());
                    marcado.setWorkCode(iclockTransactionSixth.getWorkCode());
                    marcado.setTerminalSn(iclockTransactionSixth.getTerminalSn());
                    marcado.setTerminalAlias(iclockTransactionSixth.getTerminalAlias());
                    marcado.setAreaAlias(iclockTransactionSixth.getAreaAlias());
                    marcado.setLongitude(iclockTransactionSixth.getLongitude());
                    marcado.setLatitude(iclockTransactionSixth.getLatitude());
                    marcado.setGpsLocation(iclockTransactionSixth.getGpsLocation());
                    marcado.setMobile(iclockTransactionSixth.getMobile());
                    marcado.setSource(iclockTransactionSixth.getSource());
                    marcado.setPurpose(iclockTransactionSixth.getPurpose());
                    marcado.setCrc(iclockTransactionSixth.getCrc());
                    marcado.setIsAttendance(iclockTransactionSixth.getIsAttendance());
                    marcado.setReserved(iclockTransactionSixth.getReserved());
                    marcado.setUploadTime(iclockTransactionSixth.getUploadTime());
                    marcado.setSyncStatus(iclockTransactionSixth.getSyncStatus());
                    marcado.setSyncTime(iclockTransactionSixth.getSyncTime());
                    marcado.setIsMask(iclockTransactionSixth.getIsMask());
                    marcado.setTemperature(iclockTransactionSixth.getTemperature());
                    marcado.setEmpId(iclockTransactionSixth.getEmpId());
                    marcado.setTerminalId(iclockTransactionSixth.getTerminalId());
                    marcado.setCompanyCode(iclockTransactionSixth.getCompanyCode());

                    iclockTransactionTOService.save(marcado);

                    iclockTransactionSixth.setVerificado(true);
                    iclockTransactionSixthService.save(iclockTransactionSixth);
                }
            }

            response.put("mensaje", "Los datos se han sincronizado correctamente");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
                
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
