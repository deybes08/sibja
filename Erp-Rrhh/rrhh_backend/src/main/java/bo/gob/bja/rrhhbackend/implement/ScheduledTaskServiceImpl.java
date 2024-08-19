package bo.gob.bja.rrhhbackend.implement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import bo.gob.bja.rrhhbackend.dao.IAsignacionMunicipioDao;
import bo.gob.bja.rrhhbackend.dao.IDocumentoAsignacionDao;
import bo.gob.bja.rrhhbackend.dao.IItemMunicipioDao;
import bo.gob.bja.rrhhbackend.dao.IMemorandumDao;
import bo.gob.bja.rrhhbackend.dao.IMemorandumDesigancionDao;
import bo.gob.bja.rrhhbackend.dao.IOrganigramaDetalleDao;
import bo.gob.bja.rrhhbackend.dao.IScheduledTaskDao;
import bo.gob.bja.rrhhbackend.dao.IUnidadOrganizacionalDao;
import bo.gob.bja.rrhhbackend.dto.MunicipioAsignadoDTO;
import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;
import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.entities.MemorandumDesignacion;
import bo.gob.bja.rrhhbackend.entities.OrganigramaDetalle;
import bo.gob.bja.rrhhbackend.entities.Persona;
import bo.gob.bja.rrhhbackend.entities.ScheduledTask;
import bo.gob.bja.rrhhbackend.entities.UnidadOrganizacional;
import bo.gob.bja.rrhhbackend.services.IAsignacionMunicipioService;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ScheduledTaskServiceImpl {
    
    @Autowired
    private IScheduledTaskDao taskDao;

    @Autowired
    private IMemorandumDao memorandumDao;

    @Autowired
    private IMemorandumDesigancionDao memorandumDesignacionDao;

    @Autowired
    private IDocumentoAsignacionDao documentoAsignacionDao;

    @Autowired
    private IAsignacionMunicipioDao asignacionMunicipiosDao;

    @Autowired
    private IItemMunicipioDao itemMunicipioDao;

    @Autowired
    private IUnidadOrganizacionalDao unidadOrganizacionalDao;

    @Autowired
    private IOrganigramaDetalleDao orgranigramaDetalleDao;

    @Autowired
    private IAsignacionMunicipioService asignacionMunicipiosService;

    //@Scheduled(cron = "0 0 0 * * ?") // Se ejecuta todos los días a la medianoche
    //@Scheduled(cron = "0 * * * * *") // cada minuto
    @Scheduled(cron = "0 */2 * * * *") // cada 2 minutos
    //@Scheduled(cron = "0 */5 * * * *") // cada 5 minutos
    @Transactional
    public void updateScheduledTasks() {

        LocalDate hoy = LocalDate.now();
        LocalDate ayer = hoy.minusDays(1);

        LocalDate now = LocalDate.now();
        LocalTime hora = LocalTime.now();

        List<MemorandumDesignacion> memorandumsComisiones = memorandumDesignacionDao.memorandumsComision(ayer);

        
        if(memorandumsComisiones.isEmpty()) {
            System.out.println("No existen tareas que realizar");
        } else {
            
            for (MemorandumDesignacion memorandumDesignacion : memorandumsComisiones) {
                
                //Lógica para dar de baja a la asignación temporal (Memorandum comisión)
                memorandumDesignacion.setMotivoFinalizacion("CUMPLIMIENTO DE COMISION TEMPORAL (REGISTRO AUTORMATICO)");
                memorandumDesignacion.setMemorandumActivo(false);
    
                memorandumDesignacionDao.save(memorandumDesignacion);

                DocumentoAsignacion documentoAsignacionActual = documentoAsignacionDao
                .findByMemorandumIdMemorandumAndActivoTrue(memorandumDesignacion.getIdMemorandum());

                if(documentoAsignacionActual != null) {
                    documentoAsignacionActual.setActivo(false);
                    documentoAsignacionDao.save(documentoAsignacionActual);
                }

                //Lógica para dar de alta a su último memorandum de asignación
                Memorandum memorandumUltimo = memorandumDao.findUltimoMemorandum(memorandumDesignacion.getEmpleado().getIdpersona());
                memorandumUltimo.setMemorandumActivo(true);

                DocumentoAsignacion documentoAsignacion = documentoAsignacionDao.findUltimoDocumentoAsignacion(memorandumUltimo.getIdMemorandum());

                if( documentoAsignacion != null) {
                    documentoAsignacion.setActivo(true);
                    documentoAsignacionDao.save(documentoAsignacion);
                }
    
                memorandumDao.save(memorandumUltimo);
                
                //Lógica para actualizar la Tabla ItemMunicipio Según memorándum y Municipio
                List<MunicipioAsignadoDTO> asignacionesMunicipios = new ArrayList<>();
                asignacionesMunicipios = asignacionMunicipiosService.findMunicipiosAsignados(memorandumUltimo.getIdMemorandum());

                if(!asignacionesMunicipios.isEmpty()) {
                    for (MunicipioAsignadoDTO asignacionMunicipio : asignacionesMunicipios) {
                        itemMunicipioDao.altaItemMunicipio(memorandumUltimo.getIdMemorandum(), asignacionMunicipio.getIdMunicipio());
    
                        OrganigramaDetalle orgranigramaDetalle = orgranigramaDetalleDao.findOrganigramaDetalle(memorandumUltimo.getEmpleado().getIdpersona());
                        UnidadOrganizacional unidadOrganizacional = unidadOrganizacionalDao.unidadOrganizacionalByMemorandum(memorandumUltimo.getIdMemorandum());
    
                        orgranigramaDetalle.setUnidadorganizacional(unidadOrganizacional);
    
                        orgranigramaDetalleDao.save(orgranigramaDetalle);
                    }

                    System.out.println("Se realizo con exito la tarea");
                } else {
                    System.out.println("No tiene datos");
                }

                
                ScheduledTask task = new ScheduledTask();
                
                task.setNombre(memorandumDesignacion.getNroMemorandum());
                task.setLastRun(now);
                task.setLastHourRun(hora);
                taskDao.save(task);
            }

            System.out.println("Se ejecuto la tarea");
        }
        
    }
}
