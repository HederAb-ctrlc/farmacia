package com.medicamento.service;
import org.springframework.stereotype.Service;
import com.medicamento.model.Medicamento;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class MedicamentoService {

    private List<Medicamento> medicamentos = new ArrayList<>();

    public List<Medicamento> mostrarMedicamentos() {
        return medicamentos;
    }

    public Medicamento agregarMedicamento(Medicamento m) {
        medicamentos.add(m);
        return m;
    }
}




