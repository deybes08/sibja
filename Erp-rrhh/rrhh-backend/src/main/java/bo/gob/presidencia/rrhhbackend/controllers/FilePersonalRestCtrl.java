package bo.gob.presidencia.rrhhbackend.controllers;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.format.annotation.DateTimeFormat;

import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.services.IFilePersonalService;
import bo.gob.presidencia.rrhhbackend.services.IUploadFileService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestParam;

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
}
