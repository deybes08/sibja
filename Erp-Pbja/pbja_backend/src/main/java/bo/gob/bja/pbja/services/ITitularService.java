package bo.gob.bja.pbja.services;

import java.util.List;
import java.sql.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.pbja.entities.Titular;

public interface ITitularService {

    public List<Titular> findAll();

    public Titular findById(Long id);

    public Titular save(Titular titular);

    public void delete(Long id);
    
    public Page<Titular> findAllTitularesWithPagination(String descripcion,Pageable pageable);

    public List<Titular> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);
}
