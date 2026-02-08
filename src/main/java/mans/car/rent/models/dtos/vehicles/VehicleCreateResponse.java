package mans.car.rent.models.dtos.vehicles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * @Author Karol Sochaj
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class VehicleCreateResponse {

    private Long id;
    private int productionYear;
    private String make;
    private String model;
    private String color;
    private int engineSize;

}
