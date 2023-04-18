package bo.gob.bja.correspondencia.services;

import java.util.List;

import bo.gob.bja.correspondencia.entities.HojaDeRuta;

public interface IHojaDeRutaService {
    
    public List<HojaDeRuta> findAll();

    public HojaDeRuta findById(Long id);

    public HojaDeRuta save(HojaDeRuta hojaDeRuta);

    public void delete(Long id);
}
