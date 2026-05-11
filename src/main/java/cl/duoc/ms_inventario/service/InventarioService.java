package cl.duoc.ms_inventario.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.ms_inventario.model.Inventario;
import cl.duoc.ms_inventario.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class InventarioService {

    private final InventarioRepository repo;

    public List<Inventario> listarTodo(){ // listamos todo lo que esta en el inventario
        return repo.findAll();
    }

    public Inventario guardarInventario(Inventario inventario){
        if (repo.findByIdProducto(inventario.getIdProducto()).isPresent()) {
            throw new RuntimeException("Error: Este producto ya tiene un registro de inventario. Use 'actualizar' en su lugar.");
    }

    if (inventario.getStockActual()>10000) {
        throw new RuntimeException("Error: La cantidad de stock inicial supera la permitida en el inventario");
    }

    return repo.save(inventario);

    }
}
