package bo.gob.bja.migrador.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;

import bo.gob.bja.migrador.entities.Beneficiario;
import bo.gob.bja.migrador.entities.Genero;
import bo.gob.bja.migrador.entities.Pais;
import bo.gob.bja.migrador.entities.TipoDocumento;
import bo.gob.bja.migrador.entitiesDtos.BeneficiariosDtos;
import bo.gob.bja.migrador.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.migrador.services.IBeneficiarioService;
import bo.gob.bja.migrador.services.IGestanteSuppvService;

@Controller
public class GestanteSuppvRestCtrl {
    
    @Autowired
    private IGestanteSuppvService gestanteSuppvService;
    
    @Autowired
    private IBeneficiarioService beneficiarioService;
    
    //busca los datos del beneficiario en SQL serve y Postgres
    public BeneficiariosDtos buscaGestanteSuppvPostgres(@PathVariable String documento,@PathVariable String nacimiento) {       
        
        //Map<String, Object> response = new HashMap<>(); 
        BeneficiariosDtos response = new BeneficiariosDtos();
        try {
            Date.valueOf(nacimiento);
        } catch (Exception e) {
            response.setMensaje( "La fecha de nacimiento no es válida");
            return response;
        }
        if(documento==null || "".equals(documento)){
            response.setMensaje( "El nro de documento y la fecha de nacimiento son requeridos");
            return response;
        }else{
            Date fechaNacimiento = Date.valueOf(nacimiento);        
            List<Beneficiario> beneficiario = beneficiarioService.findByDocumentoAndFechaNacimiento(documento.trim(), fechaNacimiento);

            try {
                if(!beneficiario.isEmpty()){

                    response.setBeneficiario(beneficiario);
                    response.setEdadCadena(edadCadena(beneficiario.get(0).getFechaNacimiento()));
                    response.setMenorDeEdadMensaje(menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));                
                    response.setOrigen("Postgres");       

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
                    response.setOrigen("SqlServer GestanteBja");   
                    if(gestantes.isEmpty()){
                        gestantes = gestanteSuppvService.buscaDatosPersonaGestanteBjaPic(documento, fechaNacimiento);                    
                        response.setOrigen("SqlServer GestanteBjaPic");   
                        if(gestantes.isEmpty()){
                            gestantes = gestanteSuppvService.buscaDatosPersonaTitularGestantePic(documento, fechaNacimiento);
                            response.setOrigen("SqlServer PersonaTitularGestantePic");   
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
                        response.setEdadCadena(edadCadena(beneficiario.get(0).getFechaNacimiento()));
                        response.setMenorDeEdadMensaje(menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));  
                        response.setBeneficiario(beneficiario);
                        response.setRepetido("no");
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
                            response.setEdadCadena(edadCadena(beneficiario.get(0).getFechaNacimiento()));
                            response.setMenorDeEdadMensaje(menosEdadMensaje(beneficiario.get(0).getFechaNacimiento()));  
                            response.setBeneficiario(beneficiario);
                        }

                        response.setMensaje("Existe más de un registro del Documento ".concat(documento).concat(" en la Base de Datos, debe subsanar estos datos antes de continuar."));
                        response.setRepetido("si");
                    }else{
                        // no hay resultados
                        response.setEdadCadena("");
                        response.setMenorDeEdadMensaje("");  
                        response.setOrigen("Sin resultados");       
                        response.setBeneficiario(beneficiario);
                        response.setRepetido("no");
                    }
                }          
                return response;
            } catch (DataAccessException e) {
                response.setMensaje("Error al realizar la consulta en la base de datos");
                response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return response;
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
