package bo.gob.bja.rrhhbackend.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IAdministrativoDao;
import bo.gob.bja.rrhhbackend.dao.IAdministrativoDTODao;
import bo.gob.bja.rrhhbackend.entities.Administrativo;
import bo.gob.bja.rrhhbackend.dto.AdministrativoDTO;
import bo.gob.bja.rrhhbackend.services.IAdministrativoService;

@Service
public class AdministrativoServiceImpl implements IAdministrativoService {

    @Autowired
    private IAdministrativoDao administrativoDao;

    @Autowired
    private IAdministrativoDTODao administrativoDTODao;

    @Override
    @Transactional(readOnly = true)
    public Page<Administrativo> findEmpleadoAdministrativo(String nombre, Pageable pageable) {
        return administrativoDao.findEmpleadoAdministrativo(nombre, pageable);
    }

    @Override
    public Administrativo save(Administrativo administrativo) {
        return administrativoDao.save(administrativo);
    }

    @Override
    public Administrativo findById(Long id) {
        return administrativoDao.findById(id).orElse(null);
    }

    @Override
    public Page<AdministrativoDTO> listarAdministrativos(String nombre, Pageable pageable) {
        return administrativoDTODao.listarAdministrativos(nombre, pageable);
    }

    @Override
    public Page<AdministrativoDTO> listarAdministrativosInfraestructura(String nombre, Pageable pageable, Long iduo) {
        return administrativoDTODao.listarAdministrativosInfraestructura(nombre, pageable, iduo);
    }

    @Override
    public Page<AdministrativoDTO> listarAdministrativosActivos(String nombre, Pageable pageable) {
        return administrativoDTODao.listarAdministrativosActivos(nombre, pageable);
    }

    @Override
    public Page<AdministrativoDTO> listarAdministrativosPasivos(String nombre, Pageable pageable) {
        return administrativoDTODao.listarAdministrativosPasivos(nombre, pageable);
    }

    @Override
    public Page<AdministrativoDTO> listarAdministrativosInfraestructuraSinCondicion(String nombre, Pageable pageable) {
        return administrativoDTODao.listarAdministrativosInfraestructuraSinCondicion(nombre, pageable);
    }

}
