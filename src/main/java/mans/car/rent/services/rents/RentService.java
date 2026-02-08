package mans.car.rent.services.rents;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import mans.car.rent.mappers.rents.RentMapper;
import mans.car.rent.models.commands.rents.RentCreateCommand;
import mans.car.rent.models.dtos.rents.RentCreateResponse;
import mans.car.rent.models.entities.rents.Rent;
import mans.car.rent.models.entities.users.User;
import mans.car.rent.models.entities.vehicles.Vehicle;
import mans.car.rent.repositories.RentRepository;
import mans.car.rent.repositories.UserRepository;
import mans.car.rent.repositories.VehicleRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Author Krzysztof Pilewski
 */
@Service
@RequiredArgsConstructor
public class RentService {

    private final UserRepository userRepository;
    private final RentRepository rentRepository;
    private final VehicleRepository vehicleRepository;
    private final RentMapper rentMapper;
    private final RentValidateService rentValidateService;

    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @Transactional
    public void delete(Long rentId) {
        rentRepository.deleteById(rentId);
    }

    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    @Transactional
    public RentCreateResponse create(RentCreateCommand command) {

        rentValidateService.validateCommand(command);

        Rent entity = rentMapper.toEntity(command);

        Vehicle vehicle = findVehicle(command.getVehicleId());
        checkVehicleAvailable(vehicle, command);

        User renter = findRenter(command.getRenterId());

        entity.setVehicle(vehicle);
        entity.setRenter(renter);

        rentRepository.save(entity);
        return rentMapper.toResponse(entity);
    }



    private User findRenter(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("Not found user with id " + userId));
    }

    private void checkVehicleAvailable(Vehicle vehicle, RentCreateCommand command) {
        boolean isBooked = vehicle.getRents().stream()
                .anyMatch(rent -> rent.getFrom().equals(command.getFrom()) || rent.getTo().equals(command.getTo()));

        if (isBooked) {
            throw new IllegalArgumentException("Vehicle is already booked in this period.");
        }
    }

    private Vehicle findVehicle(Long vehicleId) {
        return vehicleRepository.findWitRentsOptimisticLockById(vehicleId).orElseThrow(() -> new EntityNotFoundException("Not found vehicle with id " + vehicleId));
    }

}
