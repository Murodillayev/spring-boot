package uz.pdp.warehouse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.pdp.warehouse.model.Warehouse;
import uz.pdp.warehouse.repository.WarehouseRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {
    private final WarehouseRepository repository;

    public void create(String name) {
        Warehouse warehouse = new Warehouse();
        warehouse.setName(name);

        repository.save(warehouse);
    }

    public List<Warehouse> getAll() {
        return repository.findAll();
    }
}
