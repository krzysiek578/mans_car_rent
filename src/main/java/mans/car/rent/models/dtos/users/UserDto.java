package mans.car.rent.models.dtos.users;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @Author Karol Sochaj
 */
@Data
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String name;
    private Set<String> grants;
}
