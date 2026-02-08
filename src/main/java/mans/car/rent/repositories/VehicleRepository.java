package mans.car.rent.repositories;

import jakarta.persistence.LockModeType;
import mans.car.rent.models.entities.vehicles.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

/**
 * @Author Karol Sochaj
 */
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Lock(LockModeType.OPTIMISTIC)
    @Query("SELECT v FROM Vehicle v LEFT JOIN FETCH v.rents")
    Optional<Vehicle> findWitRentsOptimisticLockById(long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT v FROM Vehicle v LEFT JOIN FETCH v.rents r WHERE (r.to < CURRENT_TIMESTAMP or r is null) AND v.id = :id")
    Optional<Vehicle> findWitPessimLockLockAndRentsEndedBeforeTodayById(long id);


    @Query("SELECT v FROM Vehicle v " +
            " LEFT JOIN FETCH v.rents r" +
            " LEFT JOIN FETCH r.renter ")
    Optional<Vehicle> findWithRents(long id);
    
    
}
