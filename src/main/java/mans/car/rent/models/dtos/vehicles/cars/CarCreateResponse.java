package mans.car.rent.models.dtos.vehicles.cars;

import lombok.Data;
import mans.car.rent.models.dtos.vehicles.VehicleCreateResponse;

/**
 * @Author Karol Sochaj
 */
@Data
public class CarCreateResponse extends VehicleCreateResponse {

    private int doorsCount;
    private int seatsCount;

}
