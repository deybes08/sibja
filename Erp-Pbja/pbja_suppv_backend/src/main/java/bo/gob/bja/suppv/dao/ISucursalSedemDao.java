package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.SucursalSedem;

public interface ISucursalSedemDao extends JpaRepository<SucursalSedem, Long>{
    
    SucursalSedem findByCodigoPuntoDistribucion(String codigo);
}
