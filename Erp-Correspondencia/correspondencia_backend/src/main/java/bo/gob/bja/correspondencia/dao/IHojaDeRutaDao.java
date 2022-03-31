package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.HojaDeRuta;

public interface IHojaDeRutaDao extends JpaRepository<HojaDeRuta, Long>{
    
}
