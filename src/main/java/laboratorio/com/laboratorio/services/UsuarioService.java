package laboratorio.com.laboratorio.services;

import laboratorio.com.laboratorio.model.usuario;
import java.util.List;

public interface UsuarioService {
    usuario createUser(usuario user);              
    usuario updateUser(Long id, usuario user);     
    void deleteUser(Long id);                      
    List<usuario> getAllUsers();                   
    usuario getUserById(Long id);                  
}
