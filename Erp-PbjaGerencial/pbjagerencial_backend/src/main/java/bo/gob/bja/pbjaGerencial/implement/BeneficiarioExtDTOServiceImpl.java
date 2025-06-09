package bo.gob.bja.pbjaGerencial.implement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IBeneficiarioExtDTODao;
import bo.gob.bja.pbjaGerencial.entitiesDtos.ControlesBeneficiarioExtDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBeneficiarioExtDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.BeneficiarioExtDTO;
import bo.gob.bja.pbjaGerencial.services.IBeneficiarioExtDTOService;

@Service
public class BeneficiarioExtDTOServiceImpl implements IBeneficiarioExtDTOService{

	@Autowired
	private IBeneficiarioExtDTODao personaBJADTODao;
	
	@Override
    @Transactional(readOnly = true)
	public List<BeneficiarioExtDTO> findBeneficiarioExtDTO(String carnet, LocalDate fechaNacimiento) {
		
		List<Object[]> beneficiarioExt= personaBJADTODao.findBeneficiarioExtDTO(carnet, fechaNacimiento);	

		List<BeneficiarioExtDTO> beneficiarioExtDTO = new ArrayList<BeneficiarioExtDTO>(); 
		for( Object[] beneficario : beneficiarioExt ) {
			BeneficiarioExtDTO benifi = new BeneficiarioExtDTO();
			benifi.setId(Long.parseLong(beneficario[0].toString()));
			benifi.setNombreCompleto(beneficario[1].toString());
			benifi.setDocumentoIdentidad(beneficario[2].toString());
			benifi.setExpedido(beneficario[3].toString());
			benifi.setFechaNacimiento(LocalDate.parse(beneficario[4].toString()));
			benifi.setAbonoCuenta(beneficario[5].toString());
			beneficiarioExtDTO.add(benifi);		
		}
		
		return beneficiarioExtDTO;
	}

	@Override
	@Transactional(readOnly = true)
	public List<BeneficiarioExtDTO> findBeneficiarioExtCiDTO(String carnet) {

		List<Object[]> beneficiarioExt= personaBJADTODao.findBeneficiarioExtCiDTO(carnet);

		List<BeneficiarioExtDTO> beneficiarioExtDTO = new ArrayList<BeneficiarioExtDTO>();
		for( Object[] beneficario : beneficiarioExt ) {
			BeneficiarioExtDTO benifi = new BeneficiarioExtDTO();
			benifi.setId(Long.parseLong(beneficario[0].toString()));
			benifi.setNombreCompleto(beneficario[1].toString());
			benifi.setDocumentoIdentidad(beneficario[2].toString());
			benifi.setExpedido(beneficario[3].toString());
			benifi.setFechaNacimiento(LocalDate.parse(beneficario[4].toString()));
			benifi.setAbonoCuenta(beneficario[5].toString());
			beneficiarioExtDTO.add(benifi);
		}

		return beneficiarioExtDTO;
	}

	@Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadesBeneficiarioExtDTO> findAllKardexBeneficiarioExtDTO(Long idbeneficiario) {
		
		List<Object[]> kardexBeneficiarioExt= personaBJADTODao.findAllKardexBeneficiarioExtDTO(idbeneficiario);	
		String idcorresponsabilidad = " ";
		
		List<CorresponsabilidadesBeneficiarioExtDTO> corresponsabilidadesBeneficiarioExtDTO = new ArrayList<CorresponsabilidadesBeneficiarioExtDTO>(); 
		
		for( Object[] kardex : kardexBeneficiarioExt ) {
			if( !idcorresponsabilidad.equals(kardex[0].toString()) ) {
				
				idcorresponsabilidad = kardex[0].toString();
				
				CorresponsabilidadesBeneficiarioExtDTO corresponsabilidad = new CorresponsabilidadesBeneficiarioExtDTO();
				corresponsabilidad.setIdCorresponsabilidad(Long.parseLong(kardex[0].toString()));
				corresponsabilidad.setNombreCompleto(kardex[1].toString());
				corresponsabilidad.setTipo(kardex[2].toString());
				
				List<ControlesBeneficiarioExtDTO> controlesBeneficiarioDTO = new ArrayList<ControlesBeneficiarioExtDTO>(); 			
				for( Object[] control : kardexBeneficiarioExt ) {
					if( idcorresponsabilidad.equals(control[0].toString()) ) {					
						ControlesBeneficiarioExtDTO controles = new ControlesBeneficiarioExtDTO();		
						controles.setCodigoControl(control[3].toString());
						controles.setMonto(Integer.parseInt(control[4].toString()));
						controles.setFechaSolicitud(LocalDate.parse(control[5].toString()));
						controles.setFechaPago(LocalDate.parse(control[6].toString()));
						controles.setTipoPago(control[7].toString());		
						controlesBeneficiarioDTO.add(controles);
					}	
				}			
				corresponsabilidad.setControlesBeneficiarioExt(controlesBeneficiarioDTO);

				corresponsabilidadesBeneficiarioExtDTO.add(corresponsabilidad);						
			}	
		}		
		return corresponsabilidadesBeneficiarioExtDTO;
	}

}
