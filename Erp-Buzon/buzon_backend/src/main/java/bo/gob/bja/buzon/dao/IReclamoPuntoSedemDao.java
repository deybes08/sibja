package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.ReclamoBancaria;
import bo.gob.bja.buzon.entities.ReclamoPuntoSedem;
import java.sql.Date;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IReclamoPuntoSedemDao extends JpaRepository<ReclamoPuntoSedem, Long> {

    @Query(value = "Select r.*,rr.* from buzon.reclamo_punto_sedem r join buzon.reclamo rr using (id_reclamo) join nucleo_bono.beneficiario b using(idpersona) join nucleo.persona p using(idpersona) where p.nro_documento = ?1 and p.fecha_nacimiento = ?2", nativeQuery = true)
    List<ReclamoPuntoSedem> buscarReclamo(String carnet, Date fechanacimiento);

    @Query(value = "select r.*, rr.* from buzon.reclamo_punto_sedem r join buzon.reclamo rr using(id_reclamo) join seguridad.usuariodepartamento u on u.idusuario=rr.id_usuario \n"
            + "where u.id_departamento = ?1", nativeQuery = true)
    Page<ReclamoPuntoSedem> listarReclamoPuntoSedem(Pageable pageable, Long idDepartamento);
}
