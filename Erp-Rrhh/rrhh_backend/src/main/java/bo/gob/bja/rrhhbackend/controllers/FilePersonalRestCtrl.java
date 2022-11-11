package bo.gob.bja.rrhhbackend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;
import bo.gob.bja.rrhhbackend.services.IUploadFileService;

@RestController
@RequestMapping("/api")
public class FilePersonalRestCtrl {
    
    @Autowired
    private IFilePersonalService filePersonalService;

    @Autowired
    private IUploadFileService uploadService;
    
    @GetMapping("/filepersonal/{idusuario}")
    public List<FilePersonal> buscar2(@PathVariable Long idusuario){
        return filePersonalService.findFilePersonal(idusuario);
    }

    @GetMapping("/filepersonal/bypersona/{idPersona}")
    public FilePersonal findByIdPersona(@PathVariable Long idPersona){
        return filePersonalService.findByIdPersona(idPersona);
    }
}
