package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.HojaDeRuta;

public interface IHojaDeRutaService {
    
    public List<HojaDeRuta> findAll();

    public HojaDeRuta findById(Long id);

    public HojaDeRuta save(HojaDeRuta hojaDeRuta);

    public void delete(Long id);
}
