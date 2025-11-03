package laboratorio.com.laboratorio.services;

import java.util.List;
import laboratorio.com.laboratorio.model.Laboratorio;

public interface LaboratorioService {
    Laboratorio createLaboratorio(Laboratorio laboratorio);
    Laboratorio updateLaboratorio(Long id, Laboratorio laboratorio);
    void deleteLaboratorio(Long id);
    List<Laboratorio> getAllLaboratorios();
    Laboratorio getLaboratorioById(Long id);
}