package bo.gob.bja.bancarizacion.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesBeneficiario;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservados;

public interface IEstadoBeneficiarioService {
    
	public Page<ControlesBeneficiario> findAllControlesActivadosUltimaActivacion(Pageable pageable, String busqueda);
    
	public Page<ControlesBeneficiario> findAllControlesPagadosAbono(Pageable pageable, String busqueda);
    
	public Page<ControlesObservados> findAllControlesObservadosAbono(Pageable pageable, String busqueda);
}
