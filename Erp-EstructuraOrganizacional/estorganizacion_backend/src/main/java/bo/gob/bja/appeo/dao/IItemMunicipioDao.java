package bo.gob.bja.appeo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appeo.entities.ItemMunicipio;

public interface IItemMunicipioDao extends JpaRepository<ItemMunicipio, Long> {
    
}
