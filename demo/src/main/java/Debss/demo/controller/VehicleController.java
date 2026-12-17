package Debss.demo.controller;

import Debss.demo.entity.Vehicle;
import Debss.demo.service.VehicleService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public Vehicle add(@RequestBody Vehicle v) {
        return service.add(v);
    }

    @GetMapping
    public List<Vehicle> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Vehicle getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Vehicle update(@PathVariable Integer id, @RequestBody Vehicle v) {
        return service.update(id, v);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Vehicle deleted";
    }
}
