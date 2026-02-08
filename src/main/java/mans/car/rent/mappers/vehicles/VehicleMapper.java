package mans.car.rent.mappers.vehicles;

import mans.car.rent.models.dtos.vehicles.cars.CarRentResponse;
import mans.car.rent.models.dtos.vehicles.VehicleWithRentResponse;
import mans.car.rent.models.entities.rents.Rent;
import mans.car.rent.models.entities.vehicles.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @Author Karol Sochaj
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface VehicleMapper {

    VehicleWithRentResponse toVehicleWithRentResponse(Vehicle vehicle);

    @Mapping(target = "renterId", source = "renter.id")
    CarRentResponse toRentResponse(Rent rent);


}
