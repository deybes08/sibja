package bo.gob.bja.suppv.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.entitiesDtos.PersonaTitularDto;
import bo.gob.bja.suppv.entitiesDtos.SintesisTitularesModificadosDTO;
import bo.gob.bja.suppv.entitiesSecondary.Persona;
import bo.gob.bja.suppv.services.IPersonaBjaService;
import bo.gob.bja.suppv.services.IUpdateSintesisService;
import bo.gob.bja.suppv.services.IUsuarioService;

@RestController
@RequestMapping("/api")
public class ArchivoTxtRestCtrl {

    @Autowired
    private IPersonaBjaService personaBjaService;

    @Autowired
    private IUpdateSintesisService updateSintesisService;

    @Autowired
    private IUsuarioService usuarioService;
    
    @GetMapping("/export-txt")
    public void exportTxt(HttpServletResponse response) throws IOException {
        response.setContentType("text/plain");
        response.setHeader("Content-Disposition", "attachment; filename=data.txt");

        List<SintesisTitularesModificadosDTO> data = personaBjaService.datosModificadosSintesis();

        String tipoDocumento = "CI";
        String expedido = "0";

        try (PrintWriter writer = response.getWriter()) {
            String fechaNacimiento = null;

            for (SintesisTitularesModificadosDTO txt : data) {

                String[] fn = txt.getFechaNacimiento().toString().split("-");
                String anioFn = fn[2]; // anio
                String mesFn = fn[1]; // mes
                String diaFn = fn[0]; // dia

                fechaNacimiento = diaFn + "/" + mesFn + "/" + anioFn;
                
                if(txt.getTipoDocumentoIdentidad()==0) { tipoDocumento = "CI"; }
                if(txt.getTipoDocumentoIdentidad()==1) { tipoDocumento = "CIE"; }

                expedido = obtenerCodigo(txt.getExpedido().toString());

                writer.println(" ".repeat(10 - txt.getCodigoUnico().toString().length()) + txt.getCodigoUnico() + "|"
                + txt.getCodigoMunicipio() + "|"
                + txt.getPrimerApellido() + " ".repeat(30 - txt.getPrimerApellido().length()) + "|"
                + txt.getSegundoApellido() + " ".repeat(30 - txt.getSegundoApellido().length()) + "|"
                + txt.getTercerApellido() + " ".repeat(30 - txt.getTercerApellido().length()) + "|" 
                + txt.getNombres() + " ".repeat(35 - txt.getNombres().length()) + "|" 
                + tipoDocumento + " ".repeat(3 - tipoDocumento.length()) + "|"
                + txt.getDocumentoIdentidad() + " ".repeat(25 - txt.getDocumentoIdentidad().length()) + "|"
                + expedido + "|"
                + fechaNacimiento + "|"
                + txt.getSexo() + "|"
                + txt.getCelular() + " ".repeat(60 - txt.getCelular().toString().length()) + "|"
                + "0".repeat(3) + "|"
                + " ".repeat(4) + "|"
                + "M" + "|");
            }

            updateSintesisService.updateGenerate();
        }
    }

    @PostMapping("/export-txt/titular")
    public void exportTxtBeneficioTitular(HttpServletResponse response, 
    @RequestBody PersonaTitularDto persona) throws IOException {
        response.setContentType("text/plain");
        response.setHeader("Content-Disposition", "attachment; filename=data.txt");

        String tipoDocumento = "CI";
        String expedido = "0";

        try (PrintWriter writer = response.getWriter()) {
            String fechaNacimiento = null;

            String[] fn = persona.getFechaNacimiento().toString().split("-");
            String anioFn = fn[2]; // anio
            String mesFn = fn[1]; // mes
            String diaFn = fn[0]; // dia

            fechaNacimiento = diaFn + "/" + mesFn + "/" + anioFn;
            
            if(persona.getTipoDocumentoIdentidad()=="0") { tipoDocumento = "CI"; }
            if(persona.getTipoDocumentoIdentidad()=="1") { tipoDocumento = "CIE"; }

            expedido = obtenerCodigo(persona.getExpedido().toString());
            String nombres = ""; 

            if(persona.getTercerNombre() != "") {
                nombres = persona.getPrimerNombre() + " " + persona.getSegundoNombre() + " " + persona.getTercerNombre();
            }

            if(persona.getSegundoNombre() != "" && persona.getTercerNombre() == "") {
                nombres = persona.getPrimerNombre() + " " + persona.getSegundoNombre();
            }

            writer.println(" ".repeat(10 - persona.getCodigoUnico().toString().length()) + persona.getCodigoUnico() + "|"
            + persona.getCodigoMunicipio() + "|"
            + persona.getPrimerApellido() + " ".repeat(30 - persona.getPrimerApellido().length()) + "|"
            + persona.getSegundoApellido() + " ".repeat(30 - persona.getSegundoApellido().length()) + "|"
            + persona.getTercerApellido() + " ".repeat(30 - persona.getTercerApellido().length()) + "|" 
            + nombres + " ".repeat(35 - nombres.length()) + "|" 
            + tipoDocumento + " ".repeat(3 - tipoDocumento.length()) + "|"
            + persona.getDocumentoIdentidad() + " ".repeat(25 - persona.getDocumentoIdentidad().length()) + "|"
            + expedido + "|"
            + fechaNacimiento + "|"
            + persona.getSexo() + "|"
            + persona.getCelular() + " ".repeat(60 - persona.getCelular().toString().length()) + "|"
            + "0".repeat(3) + "|"
            + " ".repeat(4) + "|"
            + persona.getEstado() + "|");
        }
    }

    @GetMapping("/modificadosSintesis")
    public List<SintesisTitularesModificadosDTO> index(){
        return personaBjaService.datosModificadosSintesis();
    }

    @GetMapping("/modificadosSintesis/usuario")
    public List<SintesisTitularesModificadosDTO> listUpdateByUsuario(){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        
        return personaBjaService.datosModificadosByUsuario(usuario.getUsuario());
    }

    private String obtenerCodigo(String codigo) {

        String expedido = "0";

        switch (codigo) {
            case "1670488456229000000":
                expedido = "10101";
                break;

            case "1670488456865000000":
                expedido = "20101";
                break;
            
            case "1670488458262000000":
                expedido = "30101";
                break;

            case "1670488459166000000":
                expedido = "40101";
                break;

            case "1670488459936000000":
                expedido = "50101";
                break;

            case "1670488460804000000":
                expedido = "60101";
                break;

            case "1670488461084000000":
                expedido = "70101";
                break;

            case "1670488462270000000":
                expedido = "80101";
                break;

            case "1670488462734000000":
                expedido = "90101";
                break;

            case "1":
                expedido = "99000";
                break;
        
            case "2":
                expedido = "10000";
                break;
        }

        return expedido;
    }
}
