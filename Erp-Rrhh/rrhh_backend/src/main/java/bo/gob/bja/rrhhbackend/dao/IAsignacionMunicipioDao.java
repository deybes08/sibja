package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;

public interface IAsignacionMunicipioDao extends JpaRepository<AsignacionMunicipio, Long> {

        @Query(value = "select am.* \n"
                        + "from rrhh.asignacion_municipio am \n"
                        + "where am.id_memorandum = :idMemorandum", nativeQuery = true)
        List<AsignacionMunicipio> findMunicipiosAsignadosMemorandum(Long idMemorandum);

        @Transactional
        @Modifying
        @Query(value = "update \n"
                        + "estructura_organizacional.item_municipio \n"
                        + "set \n"
                        + "estado = false \n"
                        + "where \n"
                        + "id_memorandum = :idMemorandum \n"
                        + "and id_municipio = :idMunicipio \n"
                        + "and idorganigramadetalle = :idDetalleOrganigrama ", nativeQuery = true)
        void actulaizarItemMunicipio(Long idMunicipio, Long idMemorandum, Long idDetalleOrganigrama);

        @Query(value = "select \n"
                        + "am.* \n"
                        + "from \n"
                        + "rrhh.asignacion_municipio am \n"
                        + "where \n"
                        + "am.activo = true \n"
                        + "and am.id_memorandum = :idMemorandum", nativeQuery = true)
        public List<AsignacionMunicipio> getMunicipiosActivos(Long idMemorandum);

        @Query(value = "select \n"
                        + "	am.id_memorandum, \n"
                        + "	am.id_municipio \n"
                        + "from \n"
                        + "	rrhh.asignacion_municipio am \n"
                        + "where \n"
                        + "	am.activo = true \n"
                        + "	and am.id_memorandum = :idMemorandum", nativeQuery = true)
        public List<Object[]> findMunicipiosAsignados(Long idMemorandum);
}
