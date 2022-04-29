package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;

public interface IContratoDao extends JpaRepository<Contrato, Long> {
    
    Page<Contrato> findByTipoContratoAndFilePersonalOrderByEstadoDesc(TipoContrato tipoContrato, FilePersonal filePersonal, Pageable pageable);
}
