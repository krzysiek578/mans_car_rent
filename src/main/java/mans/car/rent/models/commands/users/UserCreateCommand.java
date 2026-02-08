package mans.car.rent.models.commands.users;

import lombok.Data;

/**
 * @Author Karol Sochaj
 */
@Data
public class UserCreateCommand {

    private String name;
    private String password;
}
