package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.correspondencia.entities.TipoDocumento;

public interface ITipoDocumentoDao extends JpaRepository<TipoDocumento, Long>{
    
    @Query(value = "select * \n"
    +"from correspondencia.tipo_documento \n" 
    +"where (replace(upper(tipo_documento.tipo), ' ', '')) like concat('%',replace(replace(upper(:tipo),' ',''), '*', '%'), '%') \n"
    +"and estado_registro=true",    
    countQuery = "select count(*) \n"
    +"from correspondencia.tipo_documento \n" 
    +"where (replace(upper(tipo_documento.tipo), ' ', '')) like concat('%',replace(replace(upper(:tipo),' ',''), '*', '%'), '%') \n"
    +"and estado_registro=true",nativeQuery = true)
    Page<TipoDocumento> buscarTipoDocumento(String tipo, Pageable pageable);
}
