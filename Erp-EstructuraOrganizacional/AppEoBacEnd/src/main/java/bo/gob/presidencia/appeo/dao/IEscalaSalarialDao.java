package bo.gob.presidencia.appeo.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.appeo.entities.EscalaSalarial;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;


public interface IEscalaSalarialDao extends JpaRepository<EscalaSalarial, Long>{
    
    @Query(value = "select * from estructura_organizacional.escala_salarial es \n" +
        "inner join estructura_organizacional.fuente_financiamiento ff \n" +
        "on es.id_fuente_financiamiento = ff.id_fuente_financiamiento \n" +
        "inner join estructura_organizacional.categorias c \n" +
        "on c.idcategoria = es.idcategoria\n" +
        "inner join nucleo.gestion g \n" +
        "on g.id_gestion = es.id_gestion \n" +
        "where \n" +
        "ff.estado_registro is true \n" +
        "and c.estado_registro is true \n" +
        "and (replace(upper(es.denominacion_puesto),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(upper(ff.descripcion),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(upper(c.descripcion),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(upper(g.estado),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or cast(es.sueldo as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or replace(upper(ff.fuente_financiamiento),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%'))\n" +
        "and es.id_gestion = ?2 \n" +
        "order by es.idescalasalarial ,es.denominacion_puesto ",    
    countQuery = "select count(*) from estructura_organizacional.escala_salarial es \n" +
        "inner join estructura_organizacional.fuente_financiamiento ff \n" +
        "on es.id_fuente_financiamiento = ff.id_fuente_financiamiento \n" +
        "inner join estructura_organizacional.categorias c \n" +
        "on c.idcategoria = es.idcategoria\n" +
        "inner join nucleo.gestion g \n" +
        "on g.id_gestion = es.id_gestion \n" +
        "where \n" +
        "ff.estado_registro is true \n" +
        "and c.estado_registro is true \n" +
        "and (replace(upper(es.denominacion_puesto),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(upper(ff.descripcion),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(upper(c.descripcion),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or replace(upper(g.estado),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%')\n" +
        "or cast(es.sueldo as varchar) like concat('%',replace(replace(?1,' ',''), '*', '%'), '%')\n" +
        "or replace(upper(ff.fuente_financiamiento),' ', '') like concat('%',replace(replace(upper(?1),' ',''), '*', '%'), '%'))\n" +
        "and es.id_gestion = ?2 \n" +
        "order by es.idescalasalarial ,es.denominacion_puesto ",nativeQuery = true)
    Page<EscalaSalarial> findEscalaSalarial(String descripcion, Long idgestion, Pageable pageable); 

    Page<EscalaSalarial> findByGestionIdGestion(Long idGestion, Pageable pageable);

    EscalaSalarial findByEstadoAndOrganoFinanciador(String estado, OrganoFinanciador organoFinanciador);

    List<EscalaSalarial> findByGestionIdGestionAndOrganoFinanciador(Long idGestion, OrganoFinanciador organoFinanciador);

    @Transactional
    @Modifying
    @Query(value = "update estructura_organizacional.detalle_escala_salarial set estado=:estado where id_escala_salarial=:idEscalaSalarial",nativeQuery = true)
    void actulaizarDetalleEscalaSalarial(String estado, Long idEscalaSalarial);

    List<EscalaSalarial> findByEstado(String estado);
}
