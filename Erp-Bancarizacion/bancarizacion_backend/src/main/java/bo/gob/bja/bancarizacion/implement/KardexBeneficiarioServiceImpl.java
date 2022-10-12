package bo.gob.bja.bancarizacion.implement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.daoSecondary.IPersonaDao;
import bo.gob.bja.bancarizacion.entitiesDtos.ControlesBeneficiarioDTO;
import bo.gob.bja.bancarizacion.entitiesDtos.ControlesObservadosDTO;
import bo.gob.bja.bancarizacion.entitiesDtos.CorresponsabilidadesBeneficiarioDTO;
import bo.gob.bja.bancarizacion.services.IKardexBeneficiarioService;

@Service
public class KardexBeneficiarioServiceImpl implements IKardexBeneficiarioService{
	
	@Autowired
	private IPersonaDao personaDao;
	
    private static org.slf4j.Logger logger = LoggerFactory.getLogger(KardexBeneficiarioServiceImpl.class);

	@Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadesBeneficiarioDTO> findAllKardexBeneficiario(Long idbeneficiario) {	
		
	List<Object[]> kardexBeneficiario= personaDao.findAllKardexBeneficiario(idbeneficiario);			
	String idcorresponsabilidad = " ";
	
	List<CorresponsabilidadesBeneficiarioDTO> corresponsabilidadesBeneficiarioDTO = new ArrayList<CorresponsabilidadesBeneficiarioDTO>(); 
	
	for( Object[] kardex : kardexBeneficiario ) {	
		if( !idcorresponsabilidad.equals(kardex[0].toString()) ) {
			
			idcorresponsabilidad = kardex[0].toString();
			
			CorresponsabilidadesBeneficiarioDTO corresponsabilidad = new CorresponsabilidadesBeneficiarioDTO();
			corresponsabilidad.setIdCorresponsabilidad(Long.parseLong(kardex[0].toString()));
			corresponsabilidad.setFechaInscripcion(LocalDate.parse(kardex[1].toString()));
			corresponsabilidad.setCodigoBeneficiario(kardex[2].toString());
			corresponsabilidad.setFechaUltimaMenstruacion(LocalDate.parse(kardex[3].toString()));
			corresponsabilidad.setFechaNacimiento(LocalDate.parse(kardex[4].toString()));
			corresponsabilidad.setNombreCompleto(kardex[5].toString());
			corresponsabilidad.setIdEstablecimiento(Long.parseLong(kardex[6].toString()));
			corresponsabilidad.setEstablecimiento(kardex[7].toString());
			corresponsabilidad.setTipo(kardex[8].toString());      
			
			List<ControlesBeneficiarioDTO> controlesBeneficiarioDTO = new ArrayList<ControlesBeneficiarioDTO>(); 			
			for( Object[] control : kardexBeneficiario ) {
				if( idcorresponsabilidad.equals(control[0].toString()) ) {					
					ControlesBeneficiarioDTO controles = new ControlesBeneficiarioDTO();		
					controles.setCodigoTransferencia(Long.parseLong(control[9].toString()));
					controles.setIdTitular(Long.parseLong(control[10].toString()));
					controles.setIdControl(Long.parseLong(control[11].toString()));
					controles.setCodigoControl(control[12].toString());
					controles.setMonto(Integer.parseInt(control[13].toString()));
					controles.setFechaSolicitud(LocalDate.parse(control[14].toString()));
					controles.setFechaPago(LocalDate.parse(control[15].toString()));
					controles.setIdActivacion(Integer.parseInt(control[16].toString()));
					controles.setTipoPago(control[17].toString());		
					controlesBeneficiarioDTO.add(controles);
				}	
			}			
			corresponsabilidad.setControlesBeneficiario(controlesBeneficiarioDTO);
			
			List<Object[]> observacionBeneficiario= personaDao.findAllControlesObservados(idbeneficiario);
			List<ControlesObservadosDTO> controlesObservadosDTO = new ArrayList<ControlesObservadosDTO>(); 
			for( Object[] observacion : observacionBeneficiario ) {	
				if( observacion[0] != null && idcorresponsabilidad.equals(observacion[0].toString()) ){
					ControlesObservadosDTO observado = new ControlesObservadosDTO();	
					observado.setCodigoTransferencia(Long.parseLong(observacion[1].toString()));
					observado.setIdTitular(Long.parseLong(observacion[2].toString()));
					observado.setIdControl(Long.parseLong(observacion[3].toString()));
					observado.setCodigoControl(observacion[4].toString());
					observado.setMonto(Integer.parseInt(observacion[5].toString())); 
					observado.setIdActivacion(Integer.parseInt(observacion[6].toString()));
					observado.setObservacion(observacion[7].toString());
					observado.setDescripcion(observacion[8].toString());		
					observado.setFechaSolicitud(LocalDate.parse(observacion[9].toString()));
					observado.setTipo(observacion[10].toString());
					controlesObservadosDTO.add(observado);
				}			
			}
						
	    	corresponsabilidad.setControlesObservados(controlesObservadosDTO);
	    	corresponsabilidadesBeneficiarioDTO.add(corresponsabilidad);			
		}		
	}	
		return corresponsabilidadesBeneficiarioDTO;		
	}	
}
