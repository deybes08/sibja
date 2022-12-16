package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.SucursalSedem;

public interface ISucursalSedemDao extends JpaRepository<SucursalSedem, Long>{
    
    SucursalSedem findByCodigoPuntoDistribucion(String codigo);
}
