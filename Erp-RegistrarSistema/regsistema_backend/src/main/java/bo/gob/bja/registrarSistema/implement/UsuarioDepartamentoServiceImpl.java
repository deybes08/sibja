package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IUsuarioDepartamentoDao;
import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.entities.UsuarioDepartamento;
import bo.gob.bja.registrarSistema.services.IUsuarioDepartamentoService;

@Service
public class UsuarioDepartamentoServiceImpl implements IUsuarioDepartamentoService{
    
    @Autowired
    private IUsuarioDepartamentoDao usuarioDepartamentoDao;

    @Override
    public UsuarioDepartamento findById(Long id) {
        return usuarioDepartamentoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public UsuarioDepartamento save(UsuarioDepartamento usuarioDepartamento) {
        return usuarioDepartamentoDao.save(usuarioDepartamento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        usuarioDepartamentoDao.deleteById(id);
    }

    @Override
    public List<UsuarioDepartamento> departamentoAsignados(Long idusuario) {
        return usuarioDepartamentoDao.departamentoAsignados(idusuario);
    }

    @Override
    public UsuarioDepartamento findByUsuarioAndBaseTrabajoTrue(Usuario usuario) {
        return usuarioDepartamentoDao.findByUsuarioAndBaseTrabajoTrue(usuario);
    }
}
