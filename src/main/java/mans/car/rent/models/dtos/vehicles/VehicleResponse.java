package mans.car.rent.models.dtos.vehicles;

import lombok.Data;
import lombok.RequiredArgsConstructor;


/**
 * @Author Karol Sochaj
 */
@Data
@RequiredArgsConstructor
public abstract class VehicleResponse {

    private final Long id;
    private final int productionYear;
    private final String make;
    private final String model;
    private final String color;
    private final int engineSize;

}
