package mans.car.rent.models.commands.rents;

import lombok.Data;
import lombok.NonNull;

import java.time.LocalDateTime;


/**
 * @Author Krzysztof Pilewski
 */
@Data
public class RentCreateCommand {

    private LocalDateTime from;
    private LocalDateTime to;
    private Long vehicleId;
    private Long renterId;
}
