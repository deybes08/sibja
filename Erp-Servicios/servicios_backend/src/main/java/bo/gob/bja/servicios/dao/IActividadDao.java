package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.Actividad;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IActividadDao extends JpaRepository<Actividad, Long> {

    @Query(value = "select a.id_actividad, concat(p2.nombres, ' ', p2.primer_apellido, ' ', p2.segundo_apellido) as medico, \n"
            + "d.descripcion as departamento, p.descripcion as provincia, m.descripcion as municipio, a.desde,\n"
            + "d.codigo as codigo_departamento, p.codigo as codigo_provincia, m.codigo as codigo_municipio, \n"
            + "(select count(*) from subsidio.actividad_beneficiaria ab where ab.id_actividad= a.id_actividad and ab.estado_registro) as total_paquetes\n"
            + "from subsidio.actividad a join nucleo.municipio m on a.id_municipio = m.id_municipio \n"
            + "join nucleo.provincia p  on p.id_provincia = m.id_provincia \n"
            + "join nucleo.departamento d on d.id_departamento = p.id_departamento \n"
            + "join seguridad.usuario u on u.usuario = a.usuario_creacion \n"
            + "join nucleo.persona p2 on u.idpersona = p2.idpersona \n"
            + "where a.estado_registro and a.estado_actividad = 'FINALIZADO'\n"
            + "and current_date between (cast(a.desde as date) - cast('3 days' as interval)) and a.hasta \n"
            + "and extract(year from a.desde) = :gestion and extract(month from a.desde) = :mes and m.codigo  = :codigoMunicipio\n", nativeQuery = true)
    public List<Object[]> listaActividades(String codigoMunicipio, Integer mes, Integer gestion);
    
    @Query(value = "select * from subsidio.actividad where id_actividad= :idActividad and estado_actividad='FINALIZADO' ", nativeQuery = true)
    public Actividad findByIdActividad(Long idActividad);
}
