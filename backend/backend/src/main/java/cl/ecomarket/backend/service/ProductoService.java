package cl.ecomarket.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.ecomarket.backend.model.Producto;
import cl.ecomarket.backend.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto obtenerPorId (Long id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

