package mans.car.rent.services.vehicles;

import lombok.RequiredArgsConstructor;
import mans.car.rent.mappers.vehicles.CarMapper;
import mans.car.rent.models.commands.vehicles.CarCreateCommand;
import mans.car.rent.models.dtos.vehicles.cars.CarCreateResponse;
import mans.car.rent.models.dtos.vehicles.cars.CarResponse;
import mans.car.rent.models.entities.vehicles.Car;
import mans.car.rent.repositories.CarRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;


/**
 * @Author Karol Sochaj
 */
@Component
@RequiredArgsConstructor
public class CarService implements IVehicleService<CarCreateCommand, CarCreateResponse, CarResponse> {

    private final CarRepository repository;
    private final CarMapper mapper;

    @Override
    public String vehicleType() {
        return "car";
    }

    @Override
    public CarCreateResponse vehicleCreate(CarCreateCommand command) {
        Car entity = mapper.toEntity(command);
        entity = repository.save(entity);
        return mapper.toResponse(entity);
    }

    @Override
    public Page<CarResponse> findAll(Pageable pageable) {
        return repository.findAllCars(pageable);
    }
}
