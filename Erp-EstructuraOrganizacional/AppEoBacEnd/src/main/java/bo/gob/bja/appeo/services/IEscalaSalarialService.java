package bo.gob.presidencia.appeo.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.appeo.entities.EscalaSalarial;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;

public interface IEscalaSalarialService {

    public EscalaSalarial findById(Long id);

    public Page<EscalaSalarial> findEscalaSalarial(String descripcion, Long idgestion, Pageable pageable);

    public EscalaSalarial save(EscalaSalarial escalaSalarial);

    public Page<EscalaSalarial> findByGestionIdGestion(Long idGestion, Pageable pageable);

    public EscalaSalarial findByEstadoAndOrganoFinanciador(OrganoFinanciador organoFinanciador);

    public List<EscalaSalarial> findByGestionIdGestionAndOrganoFinanciador(Long idGestion, OrganoFinanciador organoFinanciador);

    public void actulaizarDetalleEscalaSalarial(String estado, Long idEscalaSalarial);

    public List<EscalaSalarial> findByEstado();
}
