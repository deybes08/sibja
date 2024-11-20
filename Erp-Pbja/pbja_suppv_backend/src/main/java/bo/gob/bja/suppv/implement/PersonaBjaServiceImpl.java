package bo.gob.bja.suppv.implement;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.IPersonaBjaDao;
import bo.gob.bja.suppv.entitiesDtos.PersonaTitularDto;
import bo.gob.bja.suppv.entitiesDtos.SintesisTitularesModificadosDTO;
import bo.gob.bja.suppv.entitiesSecondary.Persona;
import bo.gob.bja.suppv.services.IPersonaBjaService;


@Service
public class PersonaBjaServiceImpl implements IPersonaBjaService{
    
    @Autowired
	private IPersonaBjaDao personaDao;

    @Autowired
	private IPersonaBjaDao personaTitularDao;
	
    @Override
    @Transactional(readOnly = true)
	public Persona findByPersonaBja(String busqueda) {
        return personaDao.findByPersonaBja(busqueda);
	}

    @Override
    public List<SintesisTitularesModificadosDTO> datosModificadosSintesis() {
        List<Object[]> datos = personaDao.datosModificadosSintesis();

        List<SintesisTitularesModificadosDTO> dataSintesis = new ArrayList<>();

        for(Object[] objeto: datos) {
            SintesisTitularesModificadosDTO datoModificado = new SintesisTitularesModificadosDTO();

            datoModificado.setId(Long.parseLong(objeto[0].toString()));
            datoModificado.setDocumentoIdentidad(String.valueOf(objeto[1]).toString());
            datoModificado.setCodigoUnico(Long.parseLong(objeto[2].toString()));
            datoModificado.setNombres(objeto[3].toString());
            datoModificado.setPrimerApellido(objeto[4].toString());
            datoModificado.setSegundoApellido(objeto[5].toString());
            datoModificado.setTercerApellido(objeto[6].toString());
            datoModificado.setFechaNacimiento(LocalDate.parse(objeto[7].toString()));
            datoModificado.setCelular(Integer.parseInt(objeto[8].toString()));
            datoModificado.setExpedido(Long.parseLong(objeto[9].toString()));
            datoModificado.setSexo(objeto[10].toString());
            datoModificado.setTipoDocumentoIdentidad(Integer.parseInt(objeto[11].toString()));
            datoModificado.setCodigoMunicipio(objeto[12].toString());
            datoModificado.setUsuario(objeto[13].toString());

            dataSintesis.add(datoModificado);
        }

        return dataSintesis;
    }

    @Override
    public List<SintesisTitularesModificadosDTO> datosModificadosByUsuario(String usuario) {
        List<Object[]> datos = personaDao.datosModificadosByUsuario(usuario);

        List<SintesisTitularesModificadosDTO> dataSintesis = new ArrayList<>();

        for(Object[] objeto: datos) {
            SintesisTitularesModificadosDTO datoModificado = new SintesisTitularesModificadosDTO();

            datoModificado.setId(Long.parseLong(objeto[0].toString()));
            datoModificado.setDocumentoIdentidad(String.valueOf(objeto[1]).toString());
            datoModificado.setCodigoUnico(Long.parseLong(objeto[2].toString()));
            datoModificado.setNombres(objeto[3].toString());
            datoModificado.setPrimerApellido(objeto[4].toString());
            datoModificado.setSegundoApellido(objeto[5].toString());
            datoModificado.setTercerApellido(objeto[6].toString());
            datoModificado.setFechaNacimiento(LocalDate.parse(objeto[7].toString()));
            datoModificado.setCelular(Integer.parseInt(objeto[8].toString()));
            datoModificado.setExpedido(Long.parseLong(objeto[9].toString()));
            datoModificado.setSexo(objeto[10].toString());
            datoModificado.setTipoDocumentoIdentidad(Integer.parseInt(objeto[11].toString()));
            datoModificado.setCodigoMunicipio(objeto[12].toString());
            datoModificado.setUsuario(objeto[13].toString());

            dataSintesis.add(datoModificado);
        }

        return dataSintesis;
    }

    @Override
    public List<PersonaTitularDto> findPersonaDto(String busqueda) {

        List<Object[]> personas = personaTitularDao.findPersonaDto(busqueda);
        List<PersonaTitularDto> personasBja = new ArrayList<>();

        for (Object[] item : personas) {
            PersonaTitularDto persona = new PersonaTitularDto();

            persona.setId(item[0] != null ? Long.parseLong(item[0].toString()) : null);
            persona.setDocumentoIdentidad(item[1] != null ? item[1].toString() : "");
            persona.setCodigoUnico(item[2] != null ? Long.parseLong(item[2].toString()) : null);
            persona.setPrimerNombre(item[3] != null ? item[3].toString() : "");
            persona.setSegundoNombre(item[4] != null ? item[4].toString() : "");
            persona.setTercerNombre(item[5] != null ? item[5].toString() : "");
            persona.setPrimerApellido(item[6] != null ? item[6].toString() : "");
            persona.setSegundoApellido(item[7] != null ? item[7].toString() : "");
            persona.setTercerApellido(item[8] != null ? item[8].toString() : "");
            persona.setFechaNacimiento(item[9] != null ? LocalDate.parse(item[9].toString()) : null);
            persona.setCelular(item[10] != null ? Integer.parseInt(item[10].toString()) : 0);
            persona.setTipo(item[11] != null ? item[11].toString() : "");
            persona.setExpedido(item[12] != null ? Long.parseLong(item[12].toString()) : null);
            persona.setSexo(item[13] != null ? item[13].toString() : "");
            persona.setTipoDocumentoIdentidad(item[14] != null ? item[14].toString() : "");
            persona.setEstado(item[15] != null ? item[15].toString() : "");
            persona.setCodigoMunicipio(item[16] != null ? item[16].toString() : "");
            persona.setTitularPago(item[17] != null ? item[17].toString() : "");
            persona.setFamilia(item[18] != null ? item[18].toString() : "");

            personasBja.add(persona);
        }
    
        return personasBja;
    }
}
