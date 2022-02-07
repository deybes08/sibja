package bo.gob.presidencia.appReloj.implement;

import bo.gob.presidencia.appReloj.dao.IMarcadorBiometricoDao;
import bo.gob.presidencia.appReloj.entities.MarcadorBiometrico;
import bo.gob.presidencia.appReloj.entities.Piso;
import bo.gob.presidencia.appReloj.services.IMarcadorBiometricoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class MarcadorBiometricoServiceImpl implements IMarcadorBiometricoService{
    
    @Autowired
    private IMarcadorBiometricoDao marcadorbiometricoDao;

    @Override
    @Transactional(readOnly = true)
    public Page<MarcadorBiometrico> findAll(Pageable pageable) {
        return marcadorbiometricoDao.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public MarcadorBiometrico findById(Long id) {
        return marcadorbiometricoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MarcadorBiometrico> findByNombreMarcadorContainingIgnoreCase(String nombre, Pageable pageable) {
        return marcadorbiometricoDao.findByNombreMarcadorContainingIgnoreCase(nombre, pageable);
    }

    @Override
    @Transactional
    public MarcadorBiometrico save(MarcadorBiometrico marcadorbiometrico) {
        return marcadorbiometricoDao.save(marcadorbiometrico);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        marcadorbiometricoDao.deleteById(id);
    }

    @Override
    public Page<MarcadorBiometrico> findByPisoIdPiso(Long idpiso, Pageable pageable) {
        return marcadorbiometricoDao.findByPisoIdPiso(idpiso, pageable);
    }

    @Override
    public List<MarcadorBiometrico> findAllMarcadores() {
        return marcadorbiometricoDao.findAll();
    }
}
