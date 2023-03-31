package bo.gob.bja.appeo.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.appeo.entities.ItemMunicipio;
import bo.gob.bja.appeo.entities.Organigrama;
import bo.gob.bja.appeo.entities.OrganigramaDetalle;
import bo.gob.bja.appeo.entities.UnidadOrganizacional;
import bo.gob.bja.appeo.services.IItemMunicipioService;
import bo.gob.bja.appeo.services.IOrganigramaDetalleService;

@RestController
@RequestMapping("/api")
public class OrganigramaDetalleRestCtrl {
    
    @Autowired
    private IOrganigramaDetalleService organigramadetService;

    @Autowired
    private IItemMunicipioService itemMunicipioService;
    
    @GetMapping("/organigramaDetalle")
    public List<OrganigramaDetalle> index(){
        return organigramadetService.findByEstadoRegistro();
    }

    @GetMapping("/organigramaDetalle/itemMunicipioAsignados/{idOrganigramaDetalle}")
    public List<ItemMunicipio> findMunicipiosAsignadosByDetalleOrganigrama(@PathVariable Long idOrganigramaDetalle){
        return itemMunicipioService.findByOrganigramaDetalleIdorganigramadetalle(idOrganigramaDetalle);
    }
    
    @GetMapping("organigramaDetalle/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        OrganigramaDetalle organigramaDet = null;
        Map<String, Object> response = new HashMap<>();
        try {
            organigramaDet = organigramadetService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (organigramaDet == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<OrganigramaDetalle>(organigramaDet, HttpStatus.OK);
    }
    
    @GetMapping("organigramaDetalle/page/{page}/{organigrama}")
    public Page<OrganigramaDetalle> findByOrganigrama(@PathVariable Organigrama organigrama, @PathVariable Integer page){        
        return organigramadetService.findByOrganigrama(organigrama,PageRequest.of(page, 10));
    }
    
    @GetMapping("organigramaDetalle/unidadOrganizacional/{page}/{organigrama}/{unidadOrganizacional}")
    public Page<OrganigramaDetalle> findByUnidadOrganizacional(
            @PathVariable Organigrama organigrama,
            @PathVariable UnidadOrganizacional unidadOrganizacional,
            @PathVariable Integer page){        
        return organigramadetService.findByOrganigramaAndUnidadorganizacional(organigrama, unidadOrganizacional, PageRequest.of(page, 10));
    }
    
    @PostMapping("/organigramaDetalle")
    public ResponseEntity<?> create(@RequestBody OrganigramaDetalle organigramaDet) {
        OrganigramaDetalle organigramaDetnew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            organigramaDetnew = organigramadetService.save(organigramaDet);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("organigramaDetalle", organigramaDetnew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/organigramaDetalle/{id}")
    public ResponseEntity<?> update (@RequestBody OrganigramaDetalle organigramaDet, @PathVariable Long id){
        
        OrganigramaDetalle organigramaDetActual = organigramadetService.findById(id);
        OrganigramaDetalle organigramaDetUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (organigramaDetActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            organigramaDetActual.setDescripcion(organigramaDet.getDescripcion());
            organigramaDetActual.setFechaInicio(organigramaDet.getFechaInicio());
            organigramaDetActual.setFechaFin(organigramaDet.getFechaFin());
            organigramaDetActual.setEstado(organigramaDet.getEstado());
            organigramaDetActual.setCargos(organigramaDet.getCargos());
            organigramaDetActual.setItem(organigramaDet.getItem());
            organigramaDetActual.setPermitirConsultoria(organigramaDet.getPermitirConsultoria());
            organigramaDetActual.setUnidadorganizacional(organigramaDet.getUnidadorganizacional());
            organigramaDetActual.setOrganigrama(organigramaDet.getOrganigrama());
            organigramaDetActual.setEstadoRegistro(organigramaDet.getEstadoRegistro());
            organigramaDetUpdate = organigramadetService.save(organigramaDetActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("organigramaDetalle", organigramaDetUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/organigramaDetalle/updateComision/{id}")
    public ResponseEntity<?> updateComisionComision(@RequestBody OrganigramaDetalle organigramaDet, @PathVariable Long id){
        
        OrganigramaDetalle organigramaDetActual = organigramadetService.findById(id);
        OrganigramaDetalle organigramaDetUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (organigramaDetActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            organigramaDetActual.setUnidadorganizacional(organigramaDet.getUnidadorganizacional());
            
            organigramaDetUpdate = organigramadetService.save(organigramaDetActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("organigramaDetalle", organigramaDetUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/organigramaDetalle/detalle/{unidadOrganizacional}")
    public List<OrganigramaDetalle> listaDetalleOrganigrama(@PathVariable UnidadOrganizacional unidadOrganizacional) {
        return organigramadetService.findByUnidadorganizacionalAndEstadoRegistroTrue(unidadOrganizacional);
    }

    @GetMapping("/organigramaDetalle/detalleuo/{iduo}")
    public List<OrganigramaDetalle> listaDetalleUnidadOrganizacional(@PathVariable Long iduo) {
        return organigramadetService.findDetalleByUnidadOrganizacional(iduo);
    }

    @GetMapping("/organigramaDetalle/detalleuo/item/{iduo}")
    public List<OrganigramaDetalle> listaDetalleUnidadOrganizacionalItem(@PathVariable Long iduo) {
        return organigramadetService.findDetalleByUnidadOrganizacionalItem(iduo);
    }

    @GetMapping("/organigramaDetalle/detalleuo/eventual/{iduo}")
    public List<OrganigramaDetalle> listaDetalleUnidadOrganizacionalEventual(@PathVariable Long iduo) {
        return organigramadetService.findDetalleByUnidadOrganizacionalEventual(iduo);
    }
    
    @PostMapping("/organigramaDetalle/itemMunicipio")
    public ResponseEntity<?> createItemMunicipio(@RequestBody ItemMunicipio itemMunicipio) {

        ItemMunicipio itemMunicipioNew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            itemMunicipioNew = itemMunicipioService.save(itemMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("itemMunicipio", itemMunicipioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/organigramaDetalle/itemMunicipio/{id}")
    public ResponseEntity<?> updateItemMunicipio (@RequestBody ItemMunicipio itemMunicipio, @PathVariable Long id){
        
        ItemMunicipio itemMunicipioActual = itemMunicipioService.findById(id);
        ItemMunicipio itemMunicipioUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (itemMunicipioActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            itemMunicipioActual.setEstado(itemMunicipio.getEstado());

            itemMunicipioUpdate = itemMunicipioService.save(itemMunicipioActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("itemMunicipio", itemMunicipioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/organigramaDetalle/itemMunicipio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            itemMunicipioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
