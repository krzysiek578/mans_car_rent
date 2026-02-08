package mans.car.rent.models.commands.vehicles;

import lombok.Data;
import mans.car.rent.models.entities.vehicles.MotorcycleType;

/**
 * @Author Karol Sochaj
 */
@Data
public class MotorcycleCreateCommand extends VehicleCreateCommand {

    private MotorcycleType type;

}
