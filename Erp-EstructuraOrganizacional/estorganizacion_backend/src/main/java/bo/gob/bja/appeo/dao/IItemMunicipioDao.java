package bo.gob.bja.appeo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appeo.entities.ItemMunicipio;
import bo.gob.bja.appeo.entities.Memorandum;
import bo.gob.bja.appeo.entities.Municipio;

public interface IItemMunicipioDao extends JpaRepository<ItemMunicipio, Long> {

    List<ItemMunicipio> findByOrganigramaDetalleIdorganigramadetalle(Long IdOrganigramaDetalle);

    ItemMunicipio findByMemorandumIdMemorandum(Long idMemorandum);

    @Query(value = "select \n"
            + "im.* \n"
            + "from \n"
            + "estructura_organizacional.item_municipio im \n"
            + "where \n"
            + "im.id_memorandum = :idMemorandum \n"
            + "and \n"
            + "im.id_municipio = :idMunicipio", nativeQuery = true)
    ItemMunicipio dataItemMunicipio(Long idMemorandum, Long idMunicipio);
}
