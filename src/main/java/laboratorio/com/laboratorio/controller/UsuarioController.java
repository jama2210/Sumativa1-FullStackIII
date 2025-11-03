package laboratorio.com.laboratorio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import laboratorio.com.laboratorio.model.usuario;
import laboratorio.com.laboratorio.services.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    //Crear usuario
    @PostMapping
    public ResponseEntity<usuario> crearUsuario(@RequestBody usuario user) {
        usuario nuevoUsuario = usuarioService.createUser(user);
        return ResponseEntity.ok(nuevoUsuario);
    }

    //Obtener todos los usuarios
    @GetMapping
    public ResponseEntity<List<usuario>> obtenerTodos() {
        List<usuario> usuarios = usuarioService.getAllUsers();
        return ResponseEntity.ok(usuarios);
    }

    //Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<usuario> obtenerPorId(@PathVariable Long id) {
        usuario user = usuarioService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    //Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<usuario> actualizarUsuario(@PathVariable Long id, @RequestBody usuario user) {
        usuario actualizado = usuarioService.updateUser(id, user);
        return ResponseEntity.ok(actualizado);
    }

    //Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable Long id) {
        usuarioService.deleteUser(id);
        return ResponseEntity.ok("Usuario eliminado correctamente con ID: " + id);
    }
}
