package mans.car.rent.services.vehicles;

import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Optional.ofNullable;


/**
 * @Author Karol Sochaj
 */
@Component
public class VehicleFactory {

    private final Map<String, IVehicleService> typeServiceMap;

    public VehicleFactory(Set<IVehicleService> services) {
        typeServiceMap = services.stream().collect(Collectors.toMap(IVehicleService::vehicleType, Function.identity()));
    }

    public IVehicleService findFactory(String vehicleType) {
        return ofNullable(typeServiceMap.get(vehicleType)).orElseThrow(() -> new InputMismatchException("Invalid vehicle type: " + vehicleType));
    }

}
