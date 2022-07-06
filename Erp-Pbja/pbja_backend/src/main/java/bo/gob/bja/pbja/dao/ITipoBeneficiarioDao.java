package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.TipoBeneficiario;

public interface ITipoBeneficiarioDao extends JpaRepository<TipoBeneficiario, Long> {

    @Query(value = "select * \n"
            + "from nucleo_bono.tipo_beneficiario tb \n"
            + "inner join rrhh.parametricas p on tb.id_parametrica = p.id_parametrica \n"
            + "where p.descripcion like concat('%', replace(:descripcion, '*', '%'), '%')", countQuery = "select count(*) \n"
                    + "from nucleo_bono.tipo_beneficiario tb \n"
                    + "inner join rrhh.parametricas p on tb.id_parametrica = p.id_parametrica \n"
                    + "where p.descripcion like concat('%', replace(:descripcion, '*', '%'), '%') \n", nativeQuery = true)
    Page<TipoBeneficiario> findTipoBeneficiarioByDescripcion(String descripcion, Pageable pageable);
}
