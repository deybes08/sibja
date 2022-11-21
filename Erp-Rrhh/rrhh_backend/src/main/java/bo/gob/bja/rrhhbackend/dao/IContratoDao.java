package bo.gob.bja.rrhhbackend.dao;

import org.bouncycastle.oer.its.IValue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IContratoDao extends JpaRepository<Contrato, Long> {
    
    Page<Contrato> findByTipoContratoAndFilePersonalOrderByEstadoDesc(TipoContrato tipoContrato, FilePersonal filePersonal, Pageable pageable);
    @Query(value = "select c.*, c2.descripcion, tc.tipo_contrato, cl.ruta_respaldo from rrhh.condicion_laboral cl\n" +
            "inner join rrhh.contrato c on cl.id_condicion_laboral = c.id_condicion_laboral\n" +
            "inner join rrhh.tipo_contrato tc on tc.id_tipo_contrato = c.id_tipo_contrato\n" +
            "inner join estructura_organizacional.organigrama_detalle on cl.idorganigramadetalle = organigrama_detalle.idorganigramadetalle\n" +
            "inner join estructura_organizacional.cargos c2 on c2.idcargo = organigrama_detalle.idcargo\n" +
            "where cl.id_file_personal = :idFilePersonal and ruta_respaldo is not null and cl.estado;", nativeQuery = true)
    List<Contrato> getContratosWithRutaRespaldo(Long idFilePersonal);

    List<Contrato> findByRutaRespladoIsNotNullAndFilePersonal(FilePersonal filePersonal);
}
