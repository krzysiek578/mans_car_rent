package mans.car.rent.services.vehicles;

import mans.car.rent.models.commands.vehicles.VehicleCreateCommand;
import mans.car.rent.models.dtos.vehicles.VehicleCreateResponse;
import mans.car.rent.models.dtos.vehicles.VehicleResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

/**
 * @Author Karol Sochaj
 */
@Component
public interface IVehicleService<
        CREATE_COMMAND extends VehicleCreateCommand,
        CREATE_RESPONSE extends  VehicleCreateResponse,
        DTO extends VehicleResponse> {

    String vehicleType();
    CREATE_RESPONSE vehicleCreate(CREATE_COMMAND command);
    Page<DTO> findAll(Pageable pageable);

}
