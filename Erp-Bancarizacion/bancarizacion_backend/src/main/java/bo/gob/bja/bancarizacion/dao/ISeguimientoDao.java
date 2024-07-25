package bo.gob.bja.bancarizacion.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entities.Beneficiario;
import bo.gob.bja.bancarizacion.entities.Seguimiento;

public interface ISeguimientoDao extends JpaRepository<Seguimiento, Long> {

        @Query(value = "select \n"
                        + " b.nombrecompleto, \n"
                        + "	b.documentoidentidad, \n"
                        + "	b.fechanacimiento, \n"
                        + "	s.observacion, \n"
                        + "	s.fecharegistro, \n"
                        + "	s.usuario, \n"
                        + "	p.descripcion as motivo, \n"
                        + "	d.descripcion as departamento, \n"
                        + " dd.fecha_solicitud \n"
                        + "from \n"
                        + "	public.beneficiario_seguimiento bs \n"
                        + "inner join bancarizacion.seguimiento s on \n"
                        + "	s.idobservacion = bs.seguimientos_idobservacion \n"
                        + "inner join bancarizacion.beneficiario b on \n"
                        + "	b.idbeneficiario = bs.beneficiario_idbeneficiario \n"
                        + "inner join bancarizacion.detalle_desbancarizacion dd on \n"
                        + "	dd.idobservacion = s.idobservacion \n"
                        + "inner join nucleo.departamento d on \n"
                        + "	d.id_departamento = dd.id_departamento \n"
                        + "inner join bancarizacion.motivo_desbancarizacion md on \n"
                        + "	md.id_parametrica = dd.id_parametrica \n"
                        + "inner join rrhh.parametricas p on \n"
                        + "	p.id_parametrica = md.id_parametrica \n"
                        + "where \n"
                        + "	s.fecharegistro = current_date \n"
                        + "	and s.observacion like '%Desbancarizacion%' \n"
                        + "	and s.usuario = :usuario", nativeQuery = true)
        public List<Object[]> desbancarizados(String usuario);

        @Query(value = "select s.* \n"
                        + "from bancarizacion.beneficiario b \n"
                        + "inner join public.beneficiario_seguimiento bs on bs.beneficiario_idbeneficiario = b.idbeneficiario \n"
                        + "inner join bancarizacion.seguimiento s on s.idobservacion = bs.seguimientos_idobservacion \n"
                        + "where \n"
                        + "	s.observacion = :observacion \n"
                        + "	and b.documentoidentidad = :nroDocumento \n"
                        + "order by s.idobservacion desc \n"
                        + "limit 1", nativeQuery = true)
        Seguimiento findByObservacion(String nroDocumento, String observacion);
}
