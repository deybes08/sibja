package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IPuntoDistribucionSedemDao;
import bo.gob.bja.suppv.entities.PuntoDistribucionSedem;
import bo.gob.bja.suppv.services.IPuntoDistribucionSedemService;

@Service
public class PuntoDistribucionSedemServiceImpl implements IPuntoDistribucionSedemService{
    
    @Autowired
    private IPuntoDistribucionSedemDao puntoDistribucionSedemDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PuntoDistribucionSedem> findAll(){
        return (List<PuntoDistribucionSedem>) puntoDistribucionSedemDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PuntoDistribucionSedem findById(Long id) {
        return puntoDistribucionSedemDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PuntoDistribucionSedem save(PuntoDistribucionSedem puntoDistribucionSedem) {
        return puntoDistribucionSedemDao.save(puntoDistribucionSedem);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        puntoDistribucionSedemDao.deleteById(id);
    }

    @Override
    public Page<PuntoDistribucionSedem> findByMunicipioIdMunicipio(Long idMunicipio, Pageable pageable) {
        return puntoDistribucionSedemDao.findByMunicipioIdMunicipio(idMunicipio, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public PuntoDistribucionSedem findByCodigoPuntoDistribucion(String codigo) {
        return puntoDistribucionSedemDao.findByCodigoPuntoDistribucion(codigo);
    }

    @Override
	public List<PuntoDistribucionSedem> findAllPuntoDistribucion(Long idDepartamento) {
		return puntoDistribucionSedemDao.findAllPuntoDistribucion(idDepartamento);
	}


}
