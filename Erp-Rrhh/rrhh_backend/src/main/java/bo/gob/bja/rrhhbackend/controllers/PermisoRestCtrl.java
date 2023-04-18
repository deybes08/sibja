package bo.gob.bja.rrhhbackend.controllers;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.dto.PermisoHorasDTO;
import bo.gob.bja.rrhhbackend.entities.Correlativo;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Gestion;
import bo.gob.bja.rrhhbackend.entities.Permiso;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.ICorrelativoService;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;
import bo.gob.bja.rrhhbackend.services.IGestionService;
import bo.gob.bja.rrhhbackend.services.IPermisoService;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;
import bo.gob.bja.rrhhbackend.utils.Utils;

@RestController
@RequestMapping("/api")
public class PermisoRestCtrl {
    
    @Autowired
    private IPermisoService permisoService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private IFilePersonalService fllePersonalService;

    @Autowired
    private ICorrelativoService correlativoService;

    @Autowired
    private IGestionService gestionService;
    
    @GetMapping("/permiso")
    public List<Permiso> index(){
        return permisoService.findAll();
    }

    @GetMapping("/permiso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Permiso permiso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            permiso = permisoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (permiso==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Permiso>(permiso, HttpStatus.OK);
    }

    @GetMapping("/permiso/usuario/{idusuario}")
    public List<Permiso> buscar(@PathVariable Long idusuario){
        return permisoService.findByUsuario(idusuario);
    }

    @GetMapping("/permiso/estado/{valorListaEstado}/{idusuario}")
    public List<Permiso> buscar(@PathVariable String valorListaEstado, @PathVariable Long idusuario){
        return permisoService.findByEstado(valorListaEstado, idusuario);
    }

    @GetMapping("/permiso/filepersonal/{idusuario}")
    public List<Permiso> buscar2(@PathVariable Long idusuario){
        return permisoService.findFilePersonal(idusuario);
    }

    @GetMapping("/permiso/verificacionpermisopersonal/{idusuario}/{fechaInicioPeriodo}/{fechaTerminoPeriodo}")
    public Integer verificarpermiso(@PathVariable Long idusuario, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicioPeriodo, 
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTerminoPeriodo){
        return permisoService.consultaVerificarPermiso(idusuario, fechaInicioPeriodo, fechaTerminoPeriodo);
    }
    
    /****************************************************************/
    @GetMapping("/permiso/filepersonal/{page}/{idusuario}/{fechaInicio}/{fechaTermino}/{horaInicio}/{horaTermino}")
    public Page<Permiso> buscarFilePersonalFechasHoras(@PathVariable Integer page, @PathVariable Long idusuario,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTermino,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaTermino){
        return permisoService.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, "Eliminado", fechaInicio, fechaTermino, horaInicio, horaTermino, PageRequest.of(page, 10));
    }
    
    @GetMapping("/permiso/filepersonal/{page}/{idusuario}/{estado}/{fechaInicio}/{fechaTermino}/{horaInicio}/{horaTermino}")
    public Page<Permiso> buscarFilePersonalEstadoFechasHoras(@PathVariable Integer page, @PathVariable Long idusuario, @PathVariable String estado,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTermino,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaTermino){
        return permisoService.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estado, "Eliminado", fechaInicio, fechaTermino, horaInicio, horaTermino, PageRequest.of(page, 10));
    }
    /****************************************************************/

    @PostMapping("/permiso")
    public synchronized ResponseEntity<?> create(@RequestBody Permiso permiso) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        FilePersonal filePersonal = fllePersonalService.findbyIdUsuario(usuario.getIdusuario());

        Integer cantidadHorasMaximo = permiso.getTipoPermiso().getCantidadMaxima();
        String unidadTiempo = permiso.getTipoPermiso().getUnidadTiempo();
        String textQRCode = "";

        Permiso permisonew = null;
        Map<String, Object> response = new HashMap<>();

        if (!permiso.getTipoPermiso().getUnidadTiempo().equals("HORAS")) {
            try {
                Gestion gestion = obtenerGestionActual();
                Integer contador = obtenerContador();
                Integer nro_correlativo = Utils.generarCorrelativo(Integer.parseInt(gestion.getGestion()), contador);
                Correlativo correlativo = new Correlativo();
                correlativo.setGestion(gestion);
                correlativo.setNombre("permisos");
                correlativo.setContador(nro_correlativo);
                correlativoService.save(correlativo);
                permiso.setFechaSolicitud(LocalDate.now());
                permiso.setCorrelativo(correlativo);
                permiso.setNroFormulario(Utils.generarCodigoCorrelativo(gestion.getGestion(), nro_correlativo));
                textQRCode = "Nro. Fromulario: " + permiso.getNroFormulario() + "\nFuncionario: " + permiso.getFilePersonal().getEmpleado().getNombres() + " " + permiso.getFilePersonal().getEmpleado().getPrimerApellido() + " " + permiso.getFilePersonal().getEmpleado().getSegundoApellido() + " ";
                permiso.setBarCode(Utils.generarByteQRCode(textQRCode, 250, 250));
                permisonew = permisoService.save(permiso);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

        } else {
            Integer mes = permiso.getFechaInicio().getMonthValue();
            Integer verificar = verificarHorasAcumuladas(cantidadHorasMaximo, filePersonal.getIdFilePersonal(), permiso.getTipoPermiso().getIdLimitePermitido(), mes, permiso);
            if (verificar == -1 || verificar == 0) {
                try {
                    Gestion gestion = obtenerGestionActual();
                    Integer contador = obtenerContador();
                    Integer nro_correlativo = Utils.generarCorrelativo(Integer.parseInt(gestion.getGestion()), contador);
                    Correlativo correlativo = new Correlativo();
                    correlativo.setGestion(gestion);
                    correlativo.setNombre("permisos");
                    correlativo.setContador(nro_correlativo);
                    correlativoService.save(correlativo);
                    permiso.setFechaSolicitud(LocalDate.now());
                    permiso.setCorrelativo(correlativo);
                    permiso.setNroFormulario(Utils.generarCodigoCorrelativo(gestion.getGestion(), nro_correlativo));
                    textQRCode = "Nro. Fromulario: " + permiso.getNroFormulario() + "\nFuncioanrio: " + permiso.getFilePersonal().getEmpleado().getNombres() + " " + permiso.getFilePersonal().getEmpleado().getPrimerApellido() + " " + permiso.getFilePersonal().getEmpleado().getSegundoApellido() + " ";
                    permiso.setBarCode(Utils.generarByteQRCode(textQRCode, 250, 250));
                    permisonew = permisoService.save(permiso);
                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al realizar la consulta en la base de datos");
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                }
            } else {
                response.put("mensaje", "Limite de horas permitidas superado para el mes solicitado");
                response.put("verificar", verificar);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permiso", permisonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permiso/{id}")
    public ResponseEntity<?> update(@RequestBody Permiso permiso, @PathVariable Long id) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        FilePersonal filePersonal = fllePersonalService.findbyIdUsuario(usuario.getIdusuario());

        Integer cantidadHorasMaximo = permiso.getTipoPermiso().getCantidadMaxima();

        Permiso permisoActual = permisoService.findById(id);
        Permiso permisoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        if (!permiso.getTipoPermiso().getUnidadTiempo().equals("HORAS")) {
            try {
                permisoActual.setConcepto(permiso.getConcepto());
                permisoActual.setEstadoJustificacion(permiso.getEstadoJustificacion());
                permisoActual.setFechaInicio(permiso.getFechaInicio());
                permisoActual.setFechaSolicitud(permiso.getFechaSolicitud());
                permisoActual.setFechaTermino(permiso.getFechaTermino());
                permisoActual.setHoraInicio(permiso.getHoraInicio());
                permisoActual.setHoraTermino(permiso.getHoraTermino());
                permisoActual.setMotivo(permiso.getMotivo());
                permisoActual.setTipoPermiso(permiso.getTipoPermiso());
                permisoUpdate = permisoService.save(permisoActual);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al actualizar en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } else {
            Integer mes = permiso.getFechaInicio().getMonthValue();
            Integer verificar = verificarHorasAcumuladas(cantidadHorasMaximo, filePersonal.getIdFilePersonal(), permiso.getTipoPermiso().getIdLimitePermitido(), mes, permiso);
            if (verificar == -1 || verificar == 0) {
                try {
                    permisoActual.setConcepto(permiso.getConcepto());
                    permisoActual.setEstadoJustificacion(permiso.getEstadoJustificacion());
                    permisoActual.setFechaInicio(permiso.getFechaInicio());
                    permisoActual.setFechaSolicitud(permiso.getFechaSolicitud());
                    permisoActual.setFechaTermino(permiso.getFechaTermino());
                    permisoActual.setHoraInicio(permiso.getHoraInicio());
                    permisoActual.setHoraTermino(permiso.getHoraTermino());
                    permisoActual.setMotivo(permiso.getMotivo());
                    permisoActual.setTipoPermiso(permiso.getTipoPermiso());
                    permisoUpdate = permisoService.save(permisoActual);
                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al actualizar en la base de datos");
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
                }
            } else {
                response.put("mensaje", "Limite de horas permitidas superado para el mes solicitado");
                response.put("verificar", verificar);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        }


        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permiso", permisoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/permiso/eliminar/{id}")
    public ResponseEntity<?> eliminadoLogico(@PathVariable Long id, @RequestBody Permiso permiso) {
        
        Permiso permisoActual = permisoService.findById(id);
        Permiso permisoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (permisoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            permisoActual.setEstadoJustificacion("Eliminado");
            permisoUpdate = permisoService.save(permisoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("permiso", permisoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/permiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            permisoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    @GetMapping("/permiso/listar/{page}/{estado}/{inicio}/{fin}/{idusuario}")
    public Page<Permiso> listaDePermisosPorUsuario(
            @PathVariable Integer page,
            @PathVariable String estado,
            @PathVariable String inicio,
            @PathVariable String fin,
            @PathVariable Long idusuario
    ) {
        return permisoService.listaDePermisosPorUsuario(PageRequest.of(page, 10), estado, inicio, fin, idusuario);
    }

    @GetMapping("/permiso/listar-todos/{page}/{valor}/{estado}/{inicio}/{fin}")
    public Page<Permiso> listarTodos(
            @PathVariable Integer page,
            @PathVariable String valor,
            @PathVariable String estado,
            @PathVariable String inicio,
            @PathVariable String fin
    ) {
        return permisoService.listarTodos(PageRequest.of(page, 10), valor, estado, inicio, fin);
    }

    @GetMapping("/permiso/horas/{idFile}/{idLimite}/{mes}")
    public List<PermisoHorasDTO> permisosAnterioresHoras(@PathVariable Long idFile, @PathVariable Long idLimite, @PathVariable Integer mes) {
        List<PermisoHorasDTO> permisosAnteriores = permisoService.permisosAnterioresHoras(idFile, idLimite, mes);
        return permisosAnteriores;
    }


    public Integer verificarHorasAcumuladas(Integer cantidadHorasMaximo, Long ifFile, Long idLimite, Integer mes, Permiso perm) {
        Calendar calendar = Calendar.getInstance();
        LocalTime horaPermitidaMaxima = LocalTime.of(cantidadHorasMaximo, 0);
        // int horaPermitida = cantidadHorasMaximo * 60;
        LocalTime horasAcumuladas;
        int diff = (int) ChronoUnit.MINUTES.between(perm.getHoraTermino(), perm.getHoraInicio());
        List<PermisoHorasDTO> permisosAnteriores = permisoService.permisosAnterioresHoras(ifFile, idLimite, mes);
        if (permisosAnteriores.size() > 0) {
            for (PermisoHorasDTO per : permisosAnteriores) {
                diff += ChronoUnit.MINUTES.between(per.getHora_termino(), per.getHora_inicio());
            }
        }
        int horas = Math.abs(diff / 60);
        int minutos = Math.abs(diff % 60);
        // String hrsAcumuladas = horas < 10 ? "0" + horas + ":" + minutos : horas + ":" + minutos;
        // horasAcumuladas = LocalTime.parse(hrsAcumuladas);
        horasAcumuladas = LocalTime.of(horas, minutos);
        return horasAcumuladas.compareTo(horaPermitidaMaxima);
    }

    public Gestion obtenerGestionActual() {
        Gestion gestionActual;
        gestionActual = gestionService.obtenerGestionVigente();
        return gestionActual;
    }


    @GetMapping("/permiso/contador")
    public Integer obtenerContador() {
        return correlativoService.obtenerContadorPorTipoNombre("permisos");
    }
}