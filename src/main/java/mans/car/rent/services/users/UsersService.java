package mans.car.rent.services.users;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import mans.car.rent.mappers.users.UserMapper;
import mans.car.rent.models.commands.users.UserCreateCommand;
import mans.car.rent.models.commands.users.UserGrantsAddCommand;
import mans.car.rent.models.dtos.users.UserCreateResponse;
import mans.car.rent.models.dtos.users.UserDto;
import mans.car.rent.models.entities.users.User;
import mans.car.rent.repositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;

import org.springframework.data.domain.Pageable;
import java.text.MessageFormat;

/**
 * @Author Karol Sochaj
 */
@Component
@RequiredArgsConstructor
public class UsersService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    public UserCreateResponse create(UserCreateCommand command) {
        User user = userMapper.toEntity(command);
        user = userRepository.save(user);
        return userMapper.toResponse(user);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public UserDto updateGrants(Long userId, UserGrantsAddCommand userGrantAddCommand) {
        User user = userRepository.findWithRolesById(userId).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format("Not found user by id: {0}", userId)));
        user.setRoles(userGrantAddCommand.grants());
        return userMapper.toDto(userRepository.save(user));
    }


    @PreAuthorize("hasAnyRole('ROLE_USER','ROLE_ADMIN')")
    public Page<UserDto> getAll(Pageable pageable) {
        return userRepository.findAllWithRoles(pageable).map(userMapper::toDto);
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public void delete(Long userId) {
        User user = userRepository.findByIdWithRentsPessimisticLock(userId).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format("Not found user by id: {0} or user have booked not ended rent", userId)));
        userRepository.delete(user);
    }
}
