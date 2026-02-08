package mans.car.rent.controlers.vehicles;

import lombok.RequiredArgsConstructor;
import mans.car.rent.models.commands.vehicles.VehicleCreateCommand;
import mans.car.rent.models.dtos.vehicles.VehicleCreateResponse;
import mans.car.rent.models.dtos.vehicles.VehicleResponse;
import mans.car.rent.models.dtos.vehicles.VehicleWithRentResponse;
import mans.car.rent.services.vehicles.VehicleService;
import org.apache.catalina.connector.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author Karol Sochaj
 */
@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;


    @PostMapping
    public ResponseEntity<VehicleCreateResponse> create(@RequestBody VehicleCreateCommand command) {
        return ResponseEntity.status(Response.SC_CREATED).body(vehicleService.create(command));
    }

    @GetMapping
    public Page<VehicleResponse> findAllVehicle(@RequestParam String vehicleType, Pageable pageable) {
        return vehicleService.findAll(vehicleType, pageable);
    }

    @GetMapping("/{idVehicle}")
    public VehicleWithRentResponse findVehicleWithRents(@PathVariable Long idVehicle) {
        return vehicleService.findVehicleWithRents(idVehicle);
    }

    @DeleteMapping("/{idVehicle}")
    public ResponseEntity<Void> delete(@PathVariable @Param("idVehicle") Long idVehicle) {
        vehicleService.delete(idVehicle);
        return ResponseEntity.status(Response.SC_NO_CONTENT).build();
    }

}
