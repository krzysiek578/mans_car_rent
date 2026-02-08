package mans.car.rent.mappers.users;

import mans.car.rent.models.commands.users.UserCreateCommand;
import mans.car.rent.models.dtos.users.UserCreateResponse;
import mans.car.rent.models.dtos.users.UserDto;
import mans.car.rent.models.entities.users.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.Set;

/**
 * @Author Karol Sochaj
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "rents", ignore = true)
    @Mapping(target = "roles", ignore = true)
    User toEntity(UserCreateCommand command);

    UserCreateResponse toResponse(User entity);

    @Mapping(target = "grants", source = "roles")
    UserDto toDto(User entity);

    Set<UserDto> toDto(Set<User> entity);

}
