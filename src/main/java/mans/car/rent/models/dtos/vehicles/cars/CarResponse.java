package mans.car.rent.models.dtos.vehicles.cars;

import lombok.Getter;
import mans.car.rent.models.dtos.vehicles.VehicleResponse;


/**
 * @Author Karol Sochaj
 */
@Getter
public class CarResponse extends VehicleResponse {

    private final int doorsCount;
    private final int seatsCount;

    public CarResponse(Long id, int productionYear, String make, String model, String color, int engineSize, int doorsCount, int seatsCount) {
        super(id, productionYear, make, model, color, engineSize);
        this.doorsCount = doorsCount;
        this.seatsCount = seatsCount;
    }
}
