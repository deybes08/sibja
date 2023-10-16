package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IPersonaDao;
import bo.gob.bja.servicios.entitiesDtos.DataBeneficiariaDTO;
import bo.gob.bja.servicios.entitiesDtos.MedicoDTO;
import bo.gob.bja.servicios.services.IPersonaService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonaServiceImpl implements IPersonaService {

    @Autowired
    private IPersonaDao personaDao;

    @Override
    public List<MedicoDTO> findMedicoByIdMunicipio(Long idDepartamento) {

        List<Object[]> datos = personaDao.findMedicoByIdMunicipio(idDepartamento);
        List<MedicoDTO> medicosActivos = new ArrayList<>();

        for (Object[] objeto : datos) {
            MedicoDTO medico = new MedicoDTO();

            medico.setId_medico(Long.valueOf(objeto[0].toString()));
            medico.setNro_documento(limpiarNulos(objeto[1]));
            medico.setPrimer_apellido(limpiarNulos(objeto[2]));
            medico.setSegundo_apellido(limpiarNulos(objeto[3]));
            medico.setTercer_apellido(limpiarNulos(objeto[4]));
            medico.setNombres(limpiarNulos(objeto[5]));

            medicosActivos.add(medico);
        }
        return medicosActivos;
    }

    public String limpiarNulos(Object valor) {
        String valorNoNullo = "";

        if (valor == null) {
            valorNoNullo = "";
        } else {
            valorNoNullo = valor.toString();
        }
        return valorNoNullo;
    }

    @Override
    public DataBeneficiariaDTO findDataBeneficiaria(String numeroDocumento) {

        List<Object[]> dataBeneficiarias = personaDao.findDataBeneficiaria(numeroDocumento);

        DataBeneficiariaDTO beneficiaria = new DataBeneficiariaDTO();

        Object[] objeto = dataBeneficiarias.get(0);

        beneficiaria.setFecha_nacimiento(LocalDate.parse(limpiarNulos(objeto[0])));
        beneficiaria.setCelular(Integer.parseInt(limpiarNulos(objeto[1])));
        beneficiaria.setTelefono(Integer.parseInt(limpiarNulos(objeto[2])));
        beneficiaria.setDireccion(limpiarNulos(objeto[3]));

        return beneficiaria;
    }
}
