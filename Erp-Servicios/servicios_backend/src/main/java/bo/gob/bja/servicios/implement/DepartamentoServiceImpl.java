package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IDepartamentoDao;
import bo.gob.bja.servicios.entities.Departamento;
import bo.gob.bja.servicios.entitiesDtos.DepartamentoDTO;
import bo.gob.bja.servicios.services.IDepartamentoService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartamentoServiceImpl implements IDepartamentoService {

    @Autowired
    private IDepartamentoDao departamentoDao;

    @Override
    public List<DepartamentoDTO> departamentosActivos() {

        List<Object[]> datos = departamentoDao.departamentosActivos();
        List<DepartamentoDTO> departamentos = new ArrayList<>();

        for (Object[] objeto : datos) {
            DepartamentoDTO departamento = new DepartamentoDTO();

            departamento.setIdDepartamento(Long.valueOf(objeto[0].toString()));
            departamento.setDescripcion(objeto[1].toString());
            departamento.setCodigo(objeto[2].toString());
            departamentos.add(departamento);
        }
        return departamentos;

    }

    @Override
    @Transactional(readOnly = true)
    public Departamento findById(Long idDepartamento) {
        return departamentoDao.findById(idDepartamento).orElse(null);
    }

}
