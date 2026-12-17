package Debss.demo.service;

import Debss.demo.entity.Vehicle;
import Debss.demo.repository.VehicleRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class VehicleService {

    private final VehicleRepository repo;

    public VehicleService(VehicleRepository repo) {
        this.repo = repo;
    }

    public Vehicle add(Vehicle v) {
        v.setVehicleId(null);
        return repo.save(v);
    }

    public List<Vehicle> getAll() {
        return repo.findAll();
    }

    public Vehicle getById(Integer id) {
        return repo.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found"));
    }

    public Vehicle update(Integer id, Vehicle v) {
        getById(id);
        v.setVehicleId(id);
        return repo.save(v);
    }

    public void delete(Integer id) {
        repo.delete(getById(id));
    }
}