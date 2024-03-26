package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IRedSaludDao;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IRedSaludService;

@Service
public class RedSaludServiceImpl implements IRedSaludService{
    
    @Autowired
    private IRedSaludDao redSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<RedSalud> findAll(){
        return (List<RedSalud>) redSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public RedSalud findById(Long id) {
        return redSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RedSalud save(RedSalud redSalud) {
        return redSaludDao.save(redSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        redSaludDao.deleteById(id);
    }

    @Override
    public Page<RedSalud> findByNombreRedSaludAndDepartamento(String descripcion, Long idDepartamento,
            Pageable pageable) {
        return redSaludDao.findByNombreRedSaludAndDepartamento(descripcion, idDepartamento, pageable);
    }

    @Override
    public List<RedSalud> findNoAsignados(Long idDepartamento, Long idCentroSalud) {
        return redSaludDao.findNoAsignados(idDepartamento, idCentroSalud);
    }

	@Override
	public List<RedSalud> findAllHealthRedAssignedDepartamento(Long idDepartamento) {
		return redSaludDao.findAllHealthRedAssignedDepartamento(idDepartamento);
	}

	@Override
	public List<RedSalud> findAllHealthNetworkAssignedByCodeMunicipality(List<String> codeMunicipality) {
		return redSaludDao.findAllHealthNetworkAssignedByCodeMunicipality(codeMunicipality);
	}
    

}
