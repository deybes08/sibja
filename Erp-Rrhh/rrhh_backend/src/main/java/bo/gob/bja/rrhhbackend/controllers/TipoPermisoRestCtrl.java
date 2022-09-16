package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import bo.gob.bja.rrhhbackend.services.ITipoPermisoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TipoPermisoRestCtrl {

    @Autowired
    private ITipoPermisoService tipoPermisoService;

    @GetMapping("/tipo-permiso")
    public List<TipoPermiso> index() {
        return tipoPermisoService.findAll();
    }
}
