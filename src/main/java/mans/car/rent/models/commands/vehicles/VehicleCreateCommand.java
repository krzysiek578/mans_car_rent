package mans.car.rent.models.commands.vehicles;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;


/**
 * @Author Karol Sochaj
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property =  "vehicleType",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = CarCreateCommand.class, name = "car"),
        @JsonSubTypes.Type(value = MotorcycleCreateCommand.class, name = "motorcycle")
})
@Data
public abstract class VehicleCreateCommand {

    private int productionYear;
    private String make;
    private String model;
    private String color;
    private int engineSize;

    private String vehicleType;

}
