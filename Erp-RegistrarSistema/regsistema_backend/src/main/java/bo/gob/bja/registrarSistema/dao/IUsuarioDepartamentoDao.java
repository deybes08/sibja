package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.entities.UsuarioDepartamento;

public interface IUsuarioDepartamentoDao extends JpaRepository<UsuarioDepartamento, Long> {

        @Query(value = "select u.* \n"
                + "from nucleo.departamento d \n"
                + "inner join seguridad.usuariodepartamento u on u.id_departamento = d.id_departamento \n"
                + "where u.idusuario = :idusuario \n"
                + "order by u.id_usuario_departamento", nativeQuery = true)
        List<UsuarioDepartamento> departamentoAsignados(Long idusuario);

        UsuarioDepartamento findByUsuarioAndBaseTrabajoTrue(Usuario usuario); 
}
