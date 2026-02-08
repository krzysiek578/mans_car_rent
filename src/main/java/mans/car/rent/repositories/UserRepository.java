package mans.car.rent.repositories;

import mans.car.rent.models.dtos.users.UserDto;
import mans.car.rent.models.entities.users.User;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * @Author Karol Sochaj
 */
public interface UserRepository extends JpaRepository<User, Long> {


    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.name = :name")
    Optional<User> findWithRolesByName(String name);

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.id = :id")
    Optional<User> findWithRolesById(long id );

    @Query(value = "SELECT u FROM User u LEFT JOIN FETCH u.roles r",
    countQuery = "SELECT count(u) FROM User u ")
    Page<User> findAllWithRoles(Pageable pageable);
    
    @Query(value = "SELECT u FROM User u LEFT JOIN FETCH u.rents r WHERE u.id = :userId AND (r.to < CURRENT_TIME OR r is null)")
    Optional<User> findByIdWithRentsPessimisticLock(Long userId);
}
