package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Departamento;

public interface IDepartamentoService {
    
    public List<Departamento> findAll();

    public Departamento findById(Long id);

    public Departamento save(Departamento departamento);

    public void delete(Long id);

    public List<Departamento> findByDepartamentos(String buscarDepartamento);

    public List<Departamento> findByEstadoTrue();
    
    public List<Departamento> departamentosAsignados(Long idusuario);
    
    public Departamento departamentosBaseTrabajo(Long idusuario);

    public List<Departamento> departamentoSinAsignar(Long idusuario);
    
    public List<Departamento> departamentoInfraestructura(Long id);
}
