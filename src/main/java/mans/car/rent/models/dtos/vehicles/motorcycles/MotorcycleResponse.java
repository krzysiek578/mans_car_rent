package mans.car.rent.models.dtos.vehicles.motorcycles;

import lombok.Getter;
import lombok.Setter;
import mans.car.rent.models.dtos.vehicles.VehicleResponse;
import mans.car.rent.models.entities.vehicles.MotorcycleType;


/**
 * @Author Karol Sochaj
 */
@Getter
@Setter
public class MotorcycleResponse extends VehicleResponse {
    private MotorcycleType type;

    public MotorcycleResponse(Long id, int productionYear, String make, String model, String color, int engineSize, MotorcycleType type) {
        super(id, productionYear, make, model, color, engineSize);
        this.type = type;
    }
}
