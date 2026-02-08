package mans.car.rent.models.dtos.users;

import lombok.Data;


/**
 * @Author Karol Sochaj
 */
@Data
public class UserCreateResponse {

    private Long id;
    private String name;
    private String password;
}
