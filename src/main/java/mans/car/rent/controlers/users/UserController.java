package mans.car.rent.controlers.users;

import lombok.RequiredArgsConstructor;
import mans.car.rent.models.commands.users.UserCreateCommand;
import mans.car.rent.models.commands.users.UserGrantsAddCommand;
import mans.car.rent.models.dtos.users.UserCreateResponse;
import mans.car.rent.models.dtos.users.UserDto;
import mans.car.rent.services.users.UsersService;
import org.apache.catalina.connector.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.data.domain.Pageable;

/**
 * @Author Karol Sochaj
 */
@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UsersService usersService;

    @PostMapping
    public ResponseEntity<UserCreateResponse> create(@RequestBody UserCreateCommand command) {
        return ResponseEntity.status(Response.SC_CREATED).body(usersService.create(command));
    }

    @GetMapping
    public ResponseEntity<Page<UserDto>> getAllUsers(Pageable pageable) {
        return ResponseEntity.ok(usersService.getAll(pageable));
    }

    @PutMapping(value = "/{userId}/grants")
    public ResponseEntity<UserDto> updateGrants(@PathVariable Long userId, @RequestBody UserGrantsAddCommand userGrantAddComand) {
        return ResponseEntity.ok().body(usersService.updateGrants(userId, userGrantAddComand));
    }


    @DeleteMapping("/{userId}")
    public ResponseEntity<UserCreateResponse> delete(@PathVariable Long userId) {
        usersService.delete(userId);
        return ResponseEntity.ok().build();
    }


}
