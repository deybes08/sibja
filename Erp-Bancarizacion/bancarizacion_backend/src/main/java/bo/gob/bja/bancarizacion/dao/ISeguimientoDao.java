package bo.gob.bja.bancarizacion.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entities.Seguimiento;

public interface ISeguimientoDao extends JpaRepository<Seguimiento, Long> {

    @Query(value = "select \n"
            + "	b.nombrecompleto, \n"
            + "	b.documentoidentidad, \n"
            + "	b.fechanacimiento, \n"
            + "	s.observacion, \n"
            + "	s.fecharegistro, \n"
            + "	s.usuario \n"
            + "from public.beneficiario_seguimiento bs \n"
            + "inner join bancarizacion.seguimiento s on s.idobservacion = bs.seguimientos_idobservacion \n"
            + "inner join bancarizacion.beneficiario b on b.idbeneficiario = bs.beneficiario_idbeneficiario \n"
            + "where \n"
            + "	s.fecharegistro = current_date \n"
            + "	and s.observacion like '%Desbancarizacion%'", nativeQuery = true)
    public List<Object[]> desbancarizados();
}
