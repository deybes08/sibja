package bo.gob.bja.suppv.implement;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.IPersonaBjaDao;
import bo.gob.bja.suppv.entitiesDtos.SintesisTitularesModificadosDTO;
import bo.gob.bja.suppv.entitiesSecondary.Persona;
import bo.gob.bja.suppv.services.IPersonaBjaService;


@Service
public class PersonaBjaServiceImpl implements IPersonaBjaService{
    
    @Autowired
	private IPersonaBjaDao personaDao;
	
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
}
