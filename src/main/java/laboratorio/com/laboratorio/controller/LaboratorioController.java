package laboratorio.com.laboratorio.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import laboratorio.com.laboratorio.model.Laboratorio;
import laboratorio.com.laboratorio.services.LaboratorioService;

@RestController
@RequestMapping("/laboratorios")
public class LaboratorioController {

    @Autowired
    private LaboratorioService laboratorioService;

    @PostMapping
    public ResponseEntity<Laboratorio> crear(@RequestBody Laboratorio laboratorio) {
        return ResponseEntity.ok(laboratorioService.createLaboratorio(laboratorio));
    }

    @GetMapping
    public ResponseEntity<List<Laboratorio>> listar() {
        return ResponseEntity.ok(laboratorioService.getAllLaboratorios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Laboratorio> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(laboratorioService.getLaboratorioById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Laboratorio> actualizar(@PathVariable Long id, @RequestBody Laboratorio laboratorio) {
        return ResponseEntity.ok(laboratorioService.updateLaboratorio(id, laboratorio));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        laboratorioService.deleteLaboratorio(id);
        return ResponseEntity.ok("Laboratorio eliminado correctamente con ID: " + id);
    }
}