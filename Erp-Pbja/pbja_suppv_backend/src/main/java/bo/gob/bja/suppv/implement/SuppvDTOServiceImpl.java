package bo.gob.bja.suppv.implement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.ISuppvDTODao;
import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.DetalleFormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.FormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;
import bo.gob.bja.suppv.services.ISuppvDTOService;

@Service
public class SuppvDTOServiceImpl implements ISuppvDTOService{
	
    @Autowired
    private ISuppvDTODao suppvDTODao;

	@Override
    @Transactional(readOnly = true)
	public List<GestionSuppvDTO> getAllGestionSuppv() {
		
    List<Object[]> listGestionSuppv= suppvDTODao.getAllGestionSuppv();
    	
    	List<GestionSuppvDTO> gestionSuppvDTO = new ArrayList<GestionSuppvDTO>(); 
    	
    	for( Object[] gestion : listGestionSuppv ) {	
    		GestionSuppvDTO gestionActivacion = new GestionSuppvDTO();
    		gestionActivacion.setId(Long.parseLong(gestion[0].toString()));
    		gestionActivacion.setGestion(gestion[1].toString());				
    		gestionSuppvDTO.add(gestionActivacion);				
    	}	
    		return gestionSuppvDTO;	
	}

	@Override
    @Transactional(readOnly = true)
	public List<BeneficiarioSuppvDTO> getAllBeneficiarioSuppv(String gestion, String codigo) {
		
		List<Object[]> listBeneficiarioSuppv= suppvDTODao.getAllBeneficiarioSuppv(gestion, codigo);    	
    	List<BeneficiarioSuppvDTO> beneficiarioSuppvDTO = new ArrayList<BeneficiarioSuppvDTO>(); 
    	System.out.println(String.valueOf(new Date()) );
    	
    	for( Object[]  listbeneficiario : listBeneficiarioSuppv ) {	    		
    		BeneficiarioSuppvDTO beneficiario = new BeneficiarioSuppvDTO();
        	System.out.println(" ------------------------- Lista de beneficiarios  -------------------------");
        	System.out.println(String.valueOf(new Date()) );
    		beneficiario.setIdMadre(Long.parseLong(listbeneficiario[0].toString()));
    		beneficiario.setNombreCompleto(listbeneficiario[1].toString()); 
    		beneficiario.setDocumentoIdentidad(listbeneficiario[2].toString());
    		beneficiario.setFechaNacimiento(LocalDate.parse(listbeneficiario[3].toString()));
    		beneficiario.setEmbarazos(Integer.parseInt(listbeneficiario[4].toString()));
    		beneficiario.setFormulariosPendientes(listbeneficiario[5].toString());
    		beneficiario.setIdestablecimiento(Long.parseLong(listbeneficiario[6].toString()));
    		beneficiario.setCodigo(listbeneficiario[7].toString());
    		
        	System.out.println(" -------------------------id madre -------------------------");
        	System.out.println(beneficiario.getIdMadre());
        	
    	    List<Object[]> listFormularioSuppv= suppvDTODao.getAllFormularioSuppv(gestion, beneficiario.getIdMadre());
        	List<FormularioSuppvDTO> formularioSuppvDTO = new ArrayList<FormularioSuppvDTO>(); 
        	for( Object[] listformulario : listFormularioSuppv ) {	    	
        		FormularioSuppvDTO formulario = new FormularioSuppvDTO();
            	System.out.println(" -------------------------Lista de formularios -------------------------");
            	System.out.println(String.valueOf(new Date()) );
            	
        		formulario.setIdSuppv(Long.parseLong(listformulario[0].toString()));
        		formulario.setNroFormulario(listformulario[1].toString()); 
        		formulario.setNroEmbarazo(Integer.parseInt(listformulario[2].toString())); 
        		formulario.setFum(LocalDate.parse(listformulario[3].toString()));
        		formulario.setCentroSalud(listformulario[4].toString()); 
        		formulario.setMedico(listformulario[5].toString()); 
        		formulario.setSaneado(listformulario[6].toString());
        		
        	    List<Object[]> listDetalleFormularioSuppv= suppvDTODao.getAllDetalleFormularioSuppv(gestion, beneficiario.getIdMadre());
            	List<DetalleFormularioSuppvDTO> detalleFormularioSuppvDTO = new ArrayList<DetalleFormularioSuppvDTO>(); 

            	for( Object[] listdetalle : listDetalleFormularioSuppv ) {	    	
            		DetalleFormularioSuppvDTO detalle = new DetalleFormularioSuppvDTO();
                	System.out.println(" -------------------------Lista de detalle formularios -------------------------");
                	System.out.println(String.valueOf(new Date()) );

                	
            		detalle.setIdSuppv(Long.parseLong(listdetalle[0].toString()));	            		
            		detalle.setNroFormulario(Long.parseLong(listdetalle[1].toString()));
            		detalle.setBeneficiario(listdetalle[2].toString());
            		detalle.setNroEmbarazo(Integer.parseInt(listdetalle[3].toString()));
            		detalle.setFum(LocalDate.parse(listdetalle[4].toString()));
            		detalle.setIdestablecimiento(Long.parseLong(listdetalle[5].toString()));	
            		detalle.setCentroSalud(listdetalle[6].toString());
            		detalle.setCodigoCentroSalud(listdetalle[7].toString());
            		detalle.setIddepartamento(Long.parseLong(listdetalle[8].toString()));	
            		detalle.setDepartamento(listdetalle[9].toString());
            		detalle.setIdprovincia(Long.parseLong(listdetalle[10].toString()));
            		detalle.setProvincia(listdetalle[11].toString());
            		detalle.setIdmunicipio(Long.parseLong(listdetalle[12].toString()));	
            		detalle.setMunicipio(listdetalle[13].toString());
            		detalle.setMedico(listdetalle[14].toString());        		
            		detalle.setPaquete1(LocalDate.parse(listdetalle[15].toString()));
            		detalle.setPaquete2(LocalDate.parse(listdetalle[16].toString()));	
            		detalle.setPaquete3(LocalDate.parse(listdetalle[17].toString()));	
            		detalle.setPaquete4(LocalDate.parse(listdetalle[18].toString()));
            		detalle.setTransferido(listdetalle[19].toString());
            		detalle.setSaneado(listdetalle[20].toString());
            		detalle.setCodigoDepartamento(listdetalle[21].toString());
            		detalle.setCodigoProvincia(listdetalle[22].toString());
            		detalle.setCodigoMunicipio(listdetalle[23].toString());
            		
            		detalleFormularioSuppvDTO.add(detalle);            		
            	}
        		formulario.setDetalleFormulario(detalleFormularioSuppvDTO);        		
        		formularioSuppvDTO.add(formulario);	        		
        	}
    		beneficiario.setFormularios(formularioSuppvDTO);	
    		beneficiarioSuppvDTO.add(beneficiario);				
    	}
    	System.out.println("-------------Finf armado formularios -------------------------");
    	System.out.println(String.valueOf(new Date()) );
    		return beneficiarioSuppvDTO;	
	}

    @Override
    @Transactional
	public void updateFormularioSUPPV(Long idformulario, String estado) {
		suppvDTODao.updateFormularioSUPPV(idformulario, estado);
	}

}
