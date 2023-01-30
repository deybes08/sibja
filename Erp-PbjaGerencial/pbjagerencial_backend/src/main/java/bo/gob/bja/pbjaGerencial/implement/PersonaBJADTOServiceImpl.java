package bo.gob.bja.pbjaGerencial.implement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IPersonaBJADTODao;
import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBJADTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.PersonaBJADTO;
import bo.gob.bja.pbjaGerencial.services.IPersonaBJADTOService;

@Service
public class PersonaBJADTOServiceImpl implements IPersonaBJADTOService{

	@Autowired
	private IPersonaBJADTODao personaBJADTODao;
	
	@Override
    @Transactional(readOnly = true)
	public List<PersonaBJADTO> findAllPersonasBjaDTO(String carnet, LocalDate fechaNacimiento) {
		
		List<Object[]> personanbja= personaBJADTODao.findAllPersonasBjaDTO(carnet, fechaNacimiento);	
		List<PersonaBJADTO> personaBJDTO = new ArrayList<PersonaBJADTO>(); 
		for( Object[] persona : personanbja ) {
			PersonaBJADTO person = new PersonaBJADTO();
			person.setId(Long.parseLong(persona[0].toString()));
			person.setNombreCompleto(persona[1].toString());
			person.setDocumentoIdentidad(persona[2].toString());
			person.setAbonoCuenta(persona[3].toString());
			personaBJDTO.add(person);		
		}
		
		return personaBJDTO;
	}

	@Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadesBJADTO> findAllKardexBeneficiarioDTO(Long idbeneficiario) {
		
		List<Object[]> kardexBeneficiarioDTO= personaBJADTODao.findAllKardexBeneficiarioDTO(idbeneficiario);	
		String idcorresponsabilidad = " ";
		
		List<CorresponsabilidadesBJADTO> corresponsabilidadBJDTO = new ArrayList<CorresponsabilidadesBJADTO>(); 
		
		for( Object[] kardex : kardexBeneficiarioDTO ) {
			if( !idcorresponsabilidad.equals(kardex[0].toString()) ) {
				idcorresponsabilidad = kardex[0].toString();
				
				System.out.println(kardex[0].toString()); 
				
				CorresponsabilidadesBJADTO corresponsabilidad = new CorresponsabilidadesBJADTO();
				corresponsabilidad.setIdCorresponsabilidad(Long.parseLong(kardex[0].toString()));
				corresponsabilidad.setNombreCompleto(kardex[1].toString());
				corresponsabilidad.setTipo(kardex[2].toString());
				corresponsabilidad.setCodigoControl(kardex[3].toString());
				corresponsabilidad.setMonto(Integer.parseInt(kardex[4].toString()));
				corresponsabilidad.setFechaSolicitud(LocalDate.parse(kardex[5].toString()));
				corresponsabilidad.setFechaPago(LocalDate.parse(kardex[6].toString()));
				corresponsabilidad.setTipoPago(kardex[7].toString());
				corresponsabilidadBJDTO.add(corresponsabilidad);						
			}	
		}		
		return corresponsabilidadBJDTO;
	}

}
