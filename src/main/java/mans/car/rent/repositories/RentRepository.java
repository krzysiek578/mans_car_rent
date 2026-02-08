package mans.car.rent.repositories;


import mans.car.rent.models.entities.rents.Rent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentRepository extends JpaRepository<Rent, Long> {
}
