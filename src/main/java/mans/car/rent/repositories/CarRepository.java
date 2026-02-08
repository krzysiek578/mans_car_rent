package mans.car.rent.repositories;

import mans.car.rent.models.dtos.vehicles.cars.CarResponse;
import mans.car.rent.models.entities.vehicles.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * @Author Karol Sochaj
 */
public interface CarRepository extends JpaRepository<Car, Long> {

    @Query(value = """
        SELECT new mans.car.rent.models.dtos.vehicles.cars.CarResponse(c.id, c.productionYear, c.make, c.model, c.color, c.engineSize, c.doorsCount, c.seatsCount) FROM Car c
            ORDER BY c.id
    """, countQuery = """
        SELECT COUNT(c) FROM Car c
    """)
    Page<CarResponse> findAllCars(Pageable pageable);

}
