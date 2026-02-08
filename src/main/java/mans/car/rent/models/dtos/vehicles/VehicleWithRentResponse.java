package mans.car.rent.models.dtos.vehicles;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import mans.car.rent.models.dtos.vehicles.cars.CarRentResponse;

import java.util.Set;

/**
 * @Author Karol Sochaj
 */
@Data
@RequiredArgsConstructor
public class VehicleWithRentResponse {

    private final Long id;
    private Set<CarRentResponse> rents;

}
