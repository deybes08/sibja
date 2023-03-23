package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.SucursalSedem;

public interface ISucursalSedemDao extends JpaRepository<SucursalSedem, Long>{
    
    SucursalSedem findByCodigoPuntoDistribucion(String codigo);
}
