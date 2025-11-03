package laboratorio.com.laboratorio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import laboratorio.com.laboratorio.model.usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<usuario, Long>{
    
}
