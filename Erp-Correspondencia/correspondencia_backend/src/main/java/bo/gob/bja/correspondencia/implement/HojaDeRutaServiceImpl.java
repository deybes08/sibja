package bo.gob.bja.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.correspondencia.dao.IHojaDeRutaDao;
import bo.gob.bja.correspondencia.entities.HojaDeRuta;
import bo.gob.bja.correspondencia.services.IHojaDeRutaService;

@Service
public class HojaDeRutaServiceImpl implements IHojaDeRutaService{
    
    @Autowired
    private IHojaDeRutaDao hojaDeRutaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<HojaDeRuta> findAll(){
        return (List<HojaDeRuta>) hojaDeRutaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public HojaDeRuta findById(Long id) {
        return hojaDeRutaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public HojaDeRuta save(HojaDeRuta hojaDeRuta) {
        return hojaDeRutaDao.save(hojaDeRuta);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        hojaDeRutaDao.deleteById(id);
    }
}
