package mans.car.rent.services.vehicles;

import lombok.RequiredArgsConstructor;
import mans.car.rent.mappers.vehicles.MotorcycleMapper;
import mans.car.rent.models.commands.vehicles.MotorcycleCreateCommand;
import mans.car.rent.models.dtos.vehicles.motorcycles.MotorcycleCreateResponse;
import mans.car.rent.models.dtos.vehicles.motorcycles.MotorcycleResponse;
import mans.car.rent.models.entities.vehicles.Motorcycle;
import mans.car.rent.repositories.MotorcycleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;


/**
 * @Author Karol Sochaj
 */
@Component
@RequiredArgsConstructor
public class MotorcycleService implements IVehicleService<MotorcycleCreateCommand, MotorcycleCreateResponse, MotorcycleResponse> {

    private final MotorcycleRepository repository;
    private final MotorcycleMapper mapper;

    @Override
    public String vehicleType() {
        return "motorcycle";
    }

    @Override
    public MotorcycleCreateResponse vehicleCreate(MotorcycleCreateCommand command) {
        Motorcycle entity = mapper.toEntity(command);
        entity = repository.save(entity);
        return mapper.toCreateResponse(entity);
    }

    @Override
    public Page<MotorcycleResponse> findAll(Pageable pageable) {
        return repository.findAllMotorcycle(pageable);
    }
}
