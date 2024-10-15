package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.Actividad;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IActividadDao extends JpaRepository<Actividad, Long> {

    @Query(value = "select \n"
            + "	a.id_actividad, \n"
            + "	concat(p2.nombres, \n"
            + "	' ', \n"
            + "	p2.primer_apellido, \n"
            + "	' ', \n"
            + "	p2.segundo_apellido) as medico, \n"
            + "	d.descripcion as departamento, \n"
            + "	p.descripcion as provincia, \n"
            + "	m.descripcion as municipio, \n"
            + "	a.hasta, \n"
            + "	d.codigo as codigo_departamento, \n"
            + "	p.codigo as codigo_provincia, \n"
            + "	m.codigo as codigo_municipio, \n"
            + "	( \n"
            + "	select \n"
            + "		count(*) \n"
            + "	from \n"
            + "		subsidio.actividad_beneficiaria ab \n"
            + "	where \n"
            + "		ab.id_actividad = a.id_actividad \n"
            + "		and ab.estado_registro) as total_paquetes, \n"
            + "	p3.descripcion as tipo_brigada \n"
            + "from \n"
            + "	subsidio.actividad a \n"
            + "join nucleo.municipio m on \n"
            + "	a.id_municipio = m.id_municipio \n"
            + "join nucleo.provincia p on \n"
            + "	p.id_provincia = m.id_provincia \n"
            + "join nucleo.departamento d on \n"
            + "	d.id_departamento = p.id_departamento \n"
            + "join seguridad.usuario u on \n"
            + "	u.usuario = a.usuario_creacion \n"
            + "join nucleo.persona p2 on \n"
            + "	u.idpersona = p2.idpersona \n"
            + "join nucleo_bono.tipo_area ta on \n"
            + "	ta.id_parametrica = a.id_parametrica_area \n"
            + "join rrhh.parametricas p3 on \n"
            + "	p3.id_parametrica = ta.id_parametrica \n"
            + "where \n"
            + "	a.estado_registro \n"
            + "	and a.estado_actividad = 'FINALIZADO' \n"
            + "	and current_date between (cast(a.desde as date) - cast('3 days' as interval)) and a.hasta \n"
            + "	and extract(year \n"
            + "from \n"
            + "	a.desde) = :gestion \n"
            + "	and extract(month \n"
            + "from \n"
            + "	a.desde) = :mes \n"
            + "	and m.codigo = :codigoMunicipio", nativeQuery = true)
    public List<Object[]> listaActividades(String codigoMunicipio, Integer mes, Integer gestion);

    @Query(value = "select * from subsidio.actividad where id_actividad= :idActividad and estado_actividad='FINALIZADO' ", nativeQuery = true)
    public Actividad findByIdActividad(Long idActividad);
}
