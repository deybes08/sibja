package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.ReclamoBancaria;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IReclamoBancariaDao extends JpaRepository<ReclamoBancaria, Long> {

    @Query(value = "Select r.*, rr.* from buzon.reclamo_bancaria r join buzon.reclamo rr using (id_reclamo) join buzon.beneficiario b on b.id_beneficiario=rr.idbeneficiario where b.documentoidentidad = ?1 order by rr.fecharegistro desc", nativeQuery = true)
    List<ReclamoBancaria> buscarReclamoBancaria(String carnet);

    @Query(value = "select r.*, rr.* from buzon.reclamo_bancaria r join buzon.reclamo rr using(id_reclamo) join seguridad.usuariodepartamento u on u.idusuario=rr.id_usuario \n"
            + "where u.id_departamento = ?1 and u.base_trabajo order by rr.fecharegistro desc", nativeQuery = true)
    Page<ReclamoBancaria> listarReclamoBancaria(Pageable pageable, Long idDepartamento);
}
