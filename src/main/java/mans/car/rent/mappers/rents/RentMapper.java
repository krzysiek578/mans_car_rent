package mans.car.rent.mappers.rents;

import mans.car.rent.models.commands.rents.RentCreateCommand;
import mans.car.rent.models.dtos.rents.RentCreateResponse;
import mans.car.rent.models.entities.rents.Rent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/**
 * @Author Krzysztof Pilewski
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "renter", ignore = true)
    @Mapping(target = "vehicle", ignore = true)
    Rent toEntity(RentCreateCommand command);

    RentCreateResponse toResponse(Rent entity);

}
