package mans.car.rent.mappers.vehicles;

import mans.car.rent.models.commands.vehicles.MotorcycleCreateCommand;
import mans.car.rent.models.dtos.vehicles.motorcycles.MotorcycleCreateResponse;
import mans.car.rent.models.entities.vehicles.Motorcycle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


/**
 * @Author Karol Sochaj
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface MotorcycleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "rents", ignore = true)
    Motorcycle toEntity(MotorcycleCreateCommand motorcycleCreateCommand);

    MotorcycleCreateResponse toCreateResponse(Motorcycle entity);
}
