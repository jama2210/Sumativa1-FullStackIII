package laboratorio.com.laboratorio.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import laboratorio.com.laboratorio.model.usuario;
import laboratorio.com.laboratorio.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    //Crear usuario
    public usuario createUser(usuario user) {
        return usuarioRepository.save(user);
    }

    //Actualizar usuario
    public usuario updateUser(Long id, usuario user) {
        Optional<usuario> existingUser = usuarioRepository.findById(id);

        if (existingUser.isPresent()) {
            usuario u = existingUser.get();
            u.setNombre(user.getNombre());
            u.setApellido(user.getApellido());
            u.setEmail(user.getEmail());
            u.setPassword(user.getPassword());
            u.setRol(user.getRol());
            return usuarioRepository.save(u);
        } else {
            throw new RuntimeException("Usuario con ID " + id + " no encontrado");
        }
    }

    //Eliminar usuario
    @Override
    public void deleteUser(Long id) {
        usuarioRepository.deleteById(id);
    }

     // Obtener todos los usuarios
    @Override
    public List<usuario> getAllUsers() {
        return usuarioRepository.findAll();
    }

    // Obtener usuario por ID
    @Override
    public usuario getUserById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario con ID " + id + " no encontrado"));
    }

    @PostConstruct
    public void init() {
        usuario usuario1 = new usuario();
        usuario1.setNombre("Jose");
        usuario1.setApellido("Maldonado");
        usuario1.setEmail("jose@gmail.com");
        usuario1.setPassword("Pedregal123");
        usuario1.setRol(1);

        usuario usuario2 = new usuario();
        usuario2.setNombre("Diomar");
        usuario2.setApellido("Majano");
        usuario2.setEmail("diomar@gmail.com");
        usuario2.setPassword("diomar123");
        usuario2.setRol(2);

        usuario usuario3 = new usuario();
        usuario3.setNombre("Sofia");
        usuario3.setApellido("Maldonado");
        usuario3.setEmail("sofia@gmail.com");
        usuario3.setPassword("sofia123");
        usuario3.setRol(2);

        usuarioRepository.saveAll(List.of(usuario1, usuario2, usuario3));
    }


}
