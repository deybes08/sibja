package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Beneficiario;
import bo.gob.bja.suppv.entities.Genero;
import bo.gob.bja.suppv.entities.Pais;
import bo.gob.bja.suppv.entities.TipoDocumento;
import java.sql.Date;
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

import bo.gob.bja.suppv.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.suppv.services.IBeneficiarioService;
import bo.gob.bja.suppv.services.IGestanteSuppvService;
import java.time.LocalDate;
import java.time.Period;

@RestController
@RequestMapping("/api")
public class GestanteSuppvRestCtrl {
    
    @Autowired
    private IGestanteSuppvService gestanteSuppvService;
    
    @Autowired
    private IBeneficiarioService beneficiarioService;
    
    //revisar la busqueda a beneficiaros en la base de datos sqlserver
    
    @GetMapping("/gestanteSuppv/buscar/{documento}/{nacimiento}")
    public List<GestanteSuppv> buscaGestanteSuppv(@PathVariable String documento,@PathVariable String nacimiento) {
        Date fechaNacimiento = Date.valueOf(nacimiento);
        return gestanteSuppvService.buscaGestanteSuppv(documento, fechaNacimiento);
    }
    
    @GetMapping("/gestanteSuppv/buscarDos/{documentoDos}/{nacimientoDos}")
    public ResponseEntity<?> buscaGestanteSuppvDos(@PathVariable String documentoDos,@PathVariable String nacimientoDos) {
        Date fechaNacimiento = Date.valueOf(nacimientoDos);

        List<GestanteSuppv> gestantes;
        Map<String, Object> response = new HashMap<>();
        
        try {
            gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBja(documentoDos, fechaNacimiento);
            // System.out.println(gestantes);
            if(gestantes.size() == 0){
                gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBjaPic(documentoDos, fechaNacimiento);
                // System.out.println(gestantes);
                if(gestantes.size() == 0){
                    gestantes = gestanteSuppvService.buscaDatosPersonaTitularGestantePic(documentoDos, fechaNacimiento);
                    // System.out.println(gestantes);
                }
            }
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("gestanteSuppv", gestantes);

        if (gestantes.size() > 2) {
            response.put("mensaje", "Existe más de un registro del Documento "
            .concat(documentoDos).concat(" en la Base de Datos"));
            response.put("repetido", "si");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        }
        
        response.put("repetido", "no");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
    }

    //busca los datos del beneficiario en SQL serve y Postgres
    @GetMapping("/gestanteSuppv/buscarTres/{documento}/{nacimiento}")
    public ResponseEntity<?> buscaGestanteSuppvPostgres(@PathVariable String documento,@PathVariable String nacimiento) {       
        
        Map<String, Object> response = new HashMap<>(); 
        try {
            Date.valueOf(nacimiento);
        } catch (Exception e) {
            response.put("mensaje", "La fecha de nacimiento no es válida");
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
        if(documento==null || "".equals(documento)){
            response.put("mensaje", "El nro de documento y la fecha de nacimiento son requeridos");
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }else{
            Date fechaNacimiento = Date.valueOf(nacimiento);        
            List<Beneficiario> beneficiario = beneficiarioService.findByDocumentoAndFechaNacimiento(documento.trim(), fechaNacimiento);

            try {
                if(!beneficiario.isEmpty()){

                    response.put("beneficiario", beneficiario);
                    response.put("edadCadena", edadCadena(beneficiario.get(0).getFechaNacimiento()));
                    response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));                
                    response.put("origen", "Postgres");       

                }else{
                    Pais pais = new Pais();
                    pais.setIdPais(23L);
                    pais.setDescripcionPais("BOLIVIA");
                    pais.setEstado(Boolean.TRUE);
                    Genero genero = new Genero();
                    genero.setIdParametrica(1L);
                    genero.setDescripcion("FEMENINO");
                    genero.setAbreviatura("F");
                    genero.setEstado(Boolean.TRUE);
                    TipoDocumento tipoDocumento = new TipoDocumento();
                    tipoDocumento.setIdTipoDocumento(1L);
                    tipoDocumento.setSiglaDocumento(null);
                    tipoDocumento.setTipoDocumento("CÉDULA DE IDENTIDAD");
                    List<GestanteSuppv> gestantes;

                    gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBja(documento, fechaNacimiento);
                    response.put("origen", "SqlServer GestanteBja");   
                    if(gestantes.isEmpty()){
                        gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBjaPic(documento, fechaNacimiento);                    
                        response.put("origen", "SqlServer GestanteBjaPic");   
                        if(gestantes.isEmpty()){
                            gestantes = gestanteSuppvService.buscaDatosPersonaTitularGestantePic(documento, fechaNacimiento);
                            response.put("origen", "SqlServer PersonaTitularGestantePic");   
                        }
                    }                                

                    if(gestantes.size()==1){
                        //arma response tipo beneficiaro con valores de gestante
                        Beneficiario insertaBeneficiario = new Beneficiario();

                        Integer celular = 0;
                        if( esNumero(gestantes.get(0).getCelular()) ){ celular =  Integer.valueOf(gestantes.get(0).getCelular()); }                  

                        insertaBeneficiario.setNroDocumento(gestantes.get(0).getDocumentoIdentidad());
                        insertaBeneficiario.setComplemento(gestantes.get(0).getComplemento());
                        insertaBeneficiario.setNombres(gestantes.get(0).getPrimerNombre()+" "+gestantes.get(0).getSegundoNombre()+" "+gestantes.get(0).getTercerNombre());
                        insertaBeneficiario.setPrimerApellido(gestantes.get(0).getPrimerApellido());
                        insertaBeneficiario.setSegundoApellido(gestantes.get(0).getSegundoApellido());
                        insertaBeneficiario.setTercerApellido(gestantes.get(0).getTercerApellido());
                        insertaBeneficiario.setCorreoElectronico(gestantes.get(0).getEmail());
                        insertaBeneficiario.setFoto(null);
                        insertaBeneficiario.setTelefono(null);
                        insertaBeneficiario.setCelular(celular );
                        insertaBeneficiario.setDireccion(gestantes.get(0).getLocalidadNacimiento());
                        insertaBeneficiario.setFechaNacimiento(gestantes.get(0).getFechaNacimiento());
                        insertaBeneficiario.setTipoSangre(null);
                        insertaBeneficiario.setExtension(gestantes.get(0).getExpedido());
                        insertaBeneficiario.setDefuncion(false);
                        insertaBeneficiario.setPioc(false);
                        insertaBeneficiario.setTipoMigrado(gestantes.get(0).getTipo());
                        insertaBeneficiario.setIdBeneficiarioMigrado(gestantes.get(0).getId() );
                        insertaBeneficiario.setCodigoUnicoMigrado(gestantes.get(0).getCodigoUnico());
                        insertaBeneficiario.setPais(pais);
                        insertaBeneficiario.setGenero(genero);
                        insertaBeneficiario.setTipoDocumento(tipoDocumento);

                        beneficiario.add(insertaBeneficiario);

                        //
                        response.put("edadCadena", edadCadena(beneficiario.get(0).getFechaNacimiento()));
                        response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));  
                        response.put("beneficiario", beneficiario);
                        response.put("repetido", "no");
                    }else if(gestantes.size() > 1){
                        for (int i = 0; i < gestantes.size(); i++) {
                            //arma response tipo beneficiaro con valores de gestante
                            Beneficiario insertaBeneficiario = new Beneficiario();

                            Integer celular = 0;
                            if( esNumero(gestantes.get(i).getCelular()) ){ celular =  Integer.valueOf(gestantes.get(i).getCelular()); }

                            insertaBeneficiario.setNroDocumento(gestantes.get(i).getDocumentoIdentidad());
                            insertaBeneficiario.setComplemento(gestantes.get(i).getComplemento());
                            insertaBeneficiario.setNombres(gestantes.get(i).getPrimerNombre()+" "+gestantes.get(i).getSegundoNombre()+" "+gestantes.get(i).getTercerNombre());
                            insertaBeneficiario.setPrimerApellido(gestantes.get(i).getPrimerApellido());
                            insertaBeneficiario.setSegundoApellido(gestantes.get(i).getSegundoApellido());
                            insertaBeneficiario.setTercerApellido(gestantes.get(i).getTercerApellido());
                            insertaBeneficiario.setCorreoElectronico(gestantes.get(i).getEmail());
                            insertaBeneficiario.setFoto(null);
                            insertaBeneficiario.setTelefono(null);
                            insertaBeneficiario.setCelular(celular);
                            insertaBeneficiario.setDireccion(gestantes.get(i).getLocalidadNacimiento());
                            insertaBeneficiario.setFechaNacimiento(gestantes.get(i).getFechaNacimiento());
                            insertaBeneficiario.setTipoSangre(null);
                            insertaBeneficiario.setExtension(gestantes.get(i).getExpedido());
                            insertaBeneficiario.setDefuncion(false);
                            insertaBeneficiario.setPioc(false);
                            insertaBeneficiario.setTipoMigrado(gestantes.get(i).getTipo());
                            insertaBeneficiario.setIdBeneficiarioMigrado(gestantes.get(i).getId());
                            insertaBeneficiario.setCodigoUnicoMigrado(gestantes.get(i).getCodigoUnico());
                            insertaBeneficiario.setPais(pais);
                            insertaBeneficiario.setGenero(genero);
                            insertaBeneficiario.setTipoDocumento(tipoDocumento);

                            beneficiario.add(insertaBeneficiario);

                            //
                            response.put("edadCadena", edadCadena(beneficiario.get(0).getFechaNacimiento()));
                            response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));  
                            response.put("beneficiario", beneficiario);
                        }

                        response.put("mensaje", "Existe más de un registro del Documento ".concat(documento).concat(" en la Base de Datos, debe subsanar estos datos antes de continuar."));
                        response.put("repetido", "si");
                    }else{
                        // no hay resultados
                        response.put("edadCadena", "");
                        response.put("menorDeEdadMensaje", "");  
                        response.put("origen", "Sin resultados");       
                        response.put("beneficiario", beneficiario);
                        response.put("repetido", "no");
                    }
                }          
                return new ResponseEntity<>(response, HttpStatus.OK);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        
    }

    //busca los datos del beneficiario en SQL serve y Postgres
    @GetMapping("/gestanteSuppv/buscarPostgres/{documento}/{nacimiento}")
    public ResponseEntity<?> buscaGestantePostgres(@PathVariable String documento,@PathVariable String nacimiento) {       
        
        Map<String, Object> response = new HashMap<>(); 
        try {
            Date.valueOf(nacimiento);
        } catch (Exception e) {
            response.put("mensaje", "La fecha de nacimiento no es válida");
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
        if(documento==null || "".equals(documento)){
            response.put("mensaje", "El nro de documento y la fecha de nacimiento son requeridos");
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }else{
            Date fechaNacimiento = Date.valueOf(nacimiento);        
            List<Beneficiario> beneficiario = beneficiarioService.findByDocumentoAndFechaNacimiento(documento.trim(), fechaNacimiento);

            try {
                if(!beneficiario.isEmpty()){

                    response.put("beneficiario", beneficiario);
                    response.put("edadCadena", edadCadena(beneficiario.get(0).getFechaNacimiento()));
                    response.put("menorDeEdadMensaje", menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));                
                    response.put("origen", "Postgres");       

                }else{
                    // no hay resultados
                    response.put("edadCadena", "");
                    response.put("menorDeEdadMensaje", "");  
                    response.put("origen", "Sin resultados");       
                    response.put("beneficiario", beneficiario);
                    response.put("repetido", "no");
                }          
                return new ResponseEntity<>(response, HttpStatus.OK);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
    }
    
    public Boolean esNumero(String s){
    if (s == null || s.equals("")) {
        return false;
    }
    return s.chars().allMatch(Character::isDigit);
    }
    
    public String edadCadena (LocalDate fechaNacimiento){
        
        Integer anio = fechaNacimiento.getYear();
        Integer mes = fechaNacimiento.getMonthValue();
        Integer dia = fechaNacimiento.getDayOfMonth();
        
        Period edad = Period.between(LocalDate.of(anio, mes, dia), LocalDate.now());        
        String mesCadena;        
        if(edad.getMonths()==1){
            mesCadena = edad.getMonths() +" mes";
        }else{
            mesCadena = edad.getMonths() +" meses";
        }                
        return edad.getYears() +" años y "+mesCadena;
        
    }
    
    public String menosEdadMensaje (LocalDate fechaNacimiento){
        
        Integer anio = fechaNacimiento.getYear();
        Integer mes = fechaNacimiento.getMonthValue();
        Integer dia = fechaNacimiento.getDayOfMonth();
        
        Period edad = Period.between(LocalDate.of(anio, mes, dia), LocalDate.now());
        String mensaje;

        if(edad.getYears()<18){
            mensaje = "BENEFICIARIA MENOR DE EDAD";
        }
        else if(edad.getYears() > 35){
            mensaje = "BENEFICIARIA MAYOR DE EDAD";
        }
        else{
            mensaje = "";
        }
        return mensaje;
    }

}
