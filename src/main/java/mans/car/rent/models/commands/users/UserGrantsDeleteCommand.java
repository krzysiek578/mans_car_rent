package mans.car.rent.models.commands.users;

import lombok.Data;

import java.util.Set;


/**
 * @Author Karol Sochaj
 */
@Data
public class UserGrantsDeleteCommand {
    Set<String> grants;
}
