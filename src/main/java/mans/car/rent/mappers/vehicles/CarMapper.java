package mans.car.rent.mappers.vehicles;

import mans.car.rent.models.commands.vehicles.CarCreateCommand;
import mans.car.rent.models.dtos.vehicles.cars.CarCreateResponse;
import mans.car.rent.models.entities.vehicles.Car;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


/**
 * @Author Karol Sochaj
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CarMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "rents", ignore = true)
    Car toEntity(CarCreateCommand carCreateCommand);

    CarCreateResponse toResponse(Car entity);
}
