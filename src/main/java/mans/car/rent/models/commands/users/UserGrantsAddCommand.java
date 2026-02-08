package mans.car.rent.models.commands.users;

import java.util.List;
import java.util.Set;

/**
 * @Author Karol Sochaj
 */
public record UserGrantsAddCommand(Set<String> grants) {

}
