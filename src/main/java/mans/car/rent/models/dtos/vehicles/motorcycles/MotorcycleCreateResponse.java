package mans.car.rent.models.dtos.vehicles.motorcycles;

import lombok.Data;
import mans.car.rent.models.dtos.vehicles.VehicleCreateResponse;
import mans.car.rent.models.entities.vehicles.MotorcycleType;


/**
 * @Author Karol Sochaj
 */
@Data
public class MotorcycleCreateResponse extends VehicleCreateResponse {

    private MotorcycleType type;

}
