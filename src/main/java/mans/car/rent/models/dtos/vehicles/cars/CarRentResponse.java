package mans.car.rent.models.dtos.vehicles.cars;

import lombok.Data;

import java.time.LocalDateTime;


/**
 * @Author Karol Sochaj
 */
@Data
public class CarRentResponse {

    private Long id;
    private LocalDateTime from;
    private LocalDateTime to;
    private Long renterId;

}
