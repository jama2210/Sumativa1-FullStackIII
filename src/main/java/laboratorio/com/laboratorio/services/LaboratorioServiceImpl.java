package laboratorio.com.laboratorio.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import laboratorio.com.laboratorio.model.Laboratorio;
import laboratorio.com.laboratorio.model.usuario;
import laboratorio.com.laboratorio.repository.LaboratorioRepository;

@Service
public class LaboratorioServiceImpl implements LaboratorioService {

    @Autowired
    private LaboratorioRepository laboratorioRepository;

    @Override
    public Laboratorio createLaboratorio(Laboratorio laboratorio) {
        return laboratorioRepository.save(laboratorio);
    }

    @Override
    public Laboratorio updateLaboratorio(Long id, Laboratorio laboratorio) {
        Optional<Laboratorio> existing = laboratorioRepository.findById(id);

        if (existing.isPresent()) {
            Laboratorio l = existing.get();
            l.setNombre(laboratorio.getNombre());
            l.setDireccion(laboratorio.getDireccion());
            l.setTelefono(laboratorio.getTelefono());
            return laboratorioRepository.save(l);
        } else {
            throw new RuntimeException("Laboratorio con ID " + id + " no encontrado");
        }
    }

    @Override
    public void deleteLaboratorio(Long id) {
        laboratorioRepository.deleteById(id);
    }

    @Override
    public List<Laboratorio> getAllLaboratorios() {
        return laboratorioRepository.findAll();
    }

    @Override
    public Laboratorio getLaboratorioById(Long id) {
        return laboratorioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Laboratorio con ID " + id + " no encontrado"));
    }

    @PostConstruct
    public void init() {
        Laboratorio laboratorio1 = new Laboratorio();
        laboratorio1.setNombre("Laboratorios Maldonado");
        laboratorio1.setDireccion("Colina 661");
        laboratorio1.setTelefono("920531220");

        Laboratorio laboratorio2 = new Laboratorio();
        laboratorio2.setNombre("Laboratorios Majano");
        laboratorio2.setDireccion("Santa Rosa 11500");
        laboratorio2.setTelefono("950541310");

        Laboratorio laboratorio3 = new Laboratorio();
        laboratorio3.setNombre("Laboratorios Arteaga");
        laboratorio3.setDireccion("Lampa 4451");
        laboratorio3.setTelefono("958417316");

        laboratorioRepository.saveAll(List.of(laboratorio1, laboratorio2, laboratorio3));
    }
}