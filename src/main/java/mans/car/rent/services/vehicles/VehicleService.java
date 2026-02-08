package mans.car.rent.services.vehicles;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import mans.car.rent.mappers.vehicles.VehicleMapper;
import mans.car.rent.models.commands.vehicles.VehicleCreateCommand;
import mans.car.rent.models.dtos.vehicles.VehicleCreateResponse;
import mans.car.rent.models.dtos.vehicles.VehicleResponse;
import mans.car.rent.models.dtos.vehicles.VehicleWithRentResponse;
import mans.car.rent.models.entities.vehicles.Vehicle;
import mans.car.rent.repositories.VehicleRepository;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


/**
 * @Author Karol Sochaj
 */
@Component
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleFactory vehicleFactory;
    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Transactional
    public VehicleCreateResponse create(VehicleCreateCommand command) {
        return vehicleFactory.findFactory(command.getVehicleType()).vehicleCreate(command);
    }

    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @Transactional(readOnly = true)
    public Page<VehicleResponse> findAll(String vehicleType, Pageable pageable) {
        return vehicleFactory.findFactory(vehicleType).findAll(pageable);
    }

    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @Transactional(readOnly = true)
    public VehicleWithRentResponse findVehicleWithRents(Long vehicleId) {
        return vehicleRepository.findWithRents(vehicleId).map(vehicleMapper::toVehicleWithRentResponse).orElseThrow(() -> new EntityNotFoundException(String.format("Vehicle with id %d is have any not ended, booked rent.", vehicleId)));
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Transactional
    public void delete(Long vehicleId) {
        Vehicle vehicleWithRentsEndedBeforeToday = vehicleRepository.findWitPessimLockLockAndRentsEndedBeforeTodayById(vehicleId).orElseThrow(() -> new EntityNotFoundException("Vehicle with id " + vehicleId + " not found"));
        if (checkIfCarHaveAnyRent(vehicleWithRentsEndedBeforeToday)) {
            throw new IllegalArgumentException(String.format("Vehicle with id %d is have any not ended, booked rent.", vehicleId));
        }
        vehicleRepository.deleteById(vehicleId);
    }

    private boolean checkIfCarHaveAnyRent(Vehicle vehicleWithRentsEndedBeforeToday) {
        return CollectionUtils.isNotEmpty(vehicleWithRentsEndedBeforeToday.getRents());
    }

}
