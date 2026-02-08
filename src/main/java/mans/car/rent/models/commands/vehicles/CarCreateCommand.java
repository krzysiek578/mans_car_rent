package mans.car.rent.models.commands.vehicles;

import lombok.Data;


/**
 * @Author Karol Sochaj
 */
@Data
public class CarCreateCommand extends VehicleCreateCommand {

    private int doorsCount;
    private int seatsCount;

}
