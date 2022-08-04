package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.entities.UsuarioDepartamento;

public interface IUsuarioDepartamentoService {

    public UsuarioDepartamento findById(Long id);
    
    public UsuarioDepartamento save(UsuarioDepartamento usuarioDepartamento);

    public void delete(Long id);

    public List<UsuarioDepartamento> departamentoAsignados(Long idusuario);

    public UsuarioDepartamento findByUsuarioAndBaseTrabajoTrue(Usuario usaurio);
}
