package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.ReclamoPuntoSedem;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IReclamoPuntoSedemDao extends JpaRepository<ReclamoPuntoSedem, Long> {

    @Query(value = "Select r.*, rr.* \n"
            + "from buzon.reclamo_punto_sedem r join buzon.reclamo rr using (id_reclamo) join buzon.beneficiario b on b.id_beneficiario = rr.idbeneficiario \n"
            + "where b.documentoidentidad  = ?1", nativeQuery = true)
    List<ReclamoPuntoSedem> buscarReclamo(String carnet);

    @Query(value = "select r.*, rr.* from buzon.reclamo_punto_sedem r join buzon.reclamo rr using(id_reclamo) join seguridad.usuariodepartamento u on u.idusuario=rr.id_usuario \n"
            + "where u.id_departamento = ?1 and u.base_trabajo", nativeQuery = true)
    Page<ReclamoPuntoSedem> listarReclamoPuntoSedem(Pageable pageable, Long idDepartamento);
}
