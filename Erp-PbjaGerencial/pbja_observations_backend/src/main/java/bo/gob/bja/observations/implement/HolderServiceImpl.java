package bo.gob.bja.observations.implement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.observations.daoSecondary.IHolderDao;
import bo.gob.bja.observations.entitiesDtos.HolderDto;
import bo.gob.bja.observations.services.IHolderService;

@Service
public class HolderServiceImpl implements IHolderService{

	@Autowired
	private IHolderDao holderDao;

	@Override
    @Transactional(readOnly = true)
	public List<HolderDto> listObservationBeneficiaryHistoryIEC(String ci) {

		List<Object[]> listObservationBeneficiaryHistoryIEC = holderDao.listObservationBeneficiaryHistoryIEC(ci);
		List<HolderDto> holderDto = new ArrayList<HolderDto>();
		
		for(Object[] listObservation : listObservationBeneficiaryHistoryIEC) {			
			HolderDto holder = new HolderDto();	
			
			holder.setCodigoUnico(Integer.parseInt(listObservation[0].toString()));       
			holder.setMunicipio(Integer.parseInt(listObservation[1].toString()));         
			holder.setPrimerApellido(listObservation[2].toString());    
			holder.setSegundoApellido(listObservation[3].toString());   
			holder.setTercerApellido(listObservation[4].toString());  
			holder.setNombres(listObservation[5].toString());           
			holder.setTipoDocumento(listObservation[6].toString());     
			holder.setCodigoDocumento(listObservation[7].toString());   
			holder.setExtencionDocumento(Integer.parseInt(listObservation[8].toString()));
			holder.setFechaNacimiento(listObservation[9].toString());   
			holder.setSexo(listObservation[10].toString());              
			holder.setCelular(Integer.parseInt(listObservation[11].toString()));           
			holder.setCodigoObservacion(listObservation[12].toString()); 
			holder.setMensaje(listObservation[13].toString());           
			holder.setTransaccion(listObservation[14].toString());       
			holder.setCampo00(Integer.parseInt(listObservation[15].toString()));           
			holder.setCampo01(Integer.parseInt(listObservation[16].toString()));           
			holder.setCampo02(Integer.parseInt(listObservation[17].toString()));           
			holder.setGestion(listObservation[18].toString());    
			holderDto.add(holder);
		}
		return holderDto;		
	}
	
}
