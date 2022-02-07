package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Contrato;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.entities.TipoContrato;

public interface IContratoDao extends JpaRepository<Contrato, Long> {
    
    Page<Contrato> findByTipoContratoAndFilePersonalOrderByEstadoDesc(TipoContrato tipoContrato, FilePersonal filePersonal, Pageable pageable);
}
