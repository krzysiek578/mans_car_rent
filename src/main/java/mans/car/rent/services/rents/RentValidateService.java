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

import java.security.InvalidParameterException;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @Author Krzysztof Pilewski
 */
@Service
@RequiredArgsConstructor
public class RentValidateService {

    public void validateCommand(RentCreateCommand command) {
        LocalDateTime from = command.getFrom();
        LocalDateTime to = command.getTo();

        if (Objects.isNull(from) || Objects.isNull(to)) {
            throw new InvalidParameterException("Rent from and to dates are required");
        }

        if (from.isAfter(to)) {
            throw new InvalidParameterException("From and to dates are not chronologically");
        }
    }

}
