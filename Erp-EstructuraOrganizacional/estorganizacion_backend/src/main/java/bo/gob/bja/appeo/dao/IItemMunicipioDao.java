package bo.gob.bja.appeo.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appeo.entities.ItemMunicipio;

public interface IItemMunicipioDao extends JpaRepository<ItemMunicipio, Long> {

    List<ItemMunicipio> findByOrganigramaDetalleIdorganigramadetalle(Long IdOrganigramaDetalle);

    ItemMunicipio findByMemorandumIdMemorandum(Long idMemorandum);

    @Transactional
    @Modifying
    @Query(value = "update \n"
            + "	estructura_organizacional.item_municipio \n"
            + "set \n"
            + "	estado = false \n"
            + "where \n"
            + "	id_memorandum = :idMemorandum \n"
            + "	and \n"
            + "	id_municipio = :idMunicipio", nativeQuery = true)
    void bajaItemMunicipio(Long idMemorandum, Long idMunicipio);

    @Transactional
    @Modifying
    @Query(value = "update \n"
            + "	estructura_organizacional.item_municipio \n"
            + "set \n"
            + "	estado = true \n"
            + "where \n"
            + "	id_memorandum = :idMemorandum \n"
            + "	and \n"
            + "	id_municipio = :idMunicipio", nativeQuery = true)
    void altaItemMunicipio(Long idMemorandum, Long idMunicipio);
}
