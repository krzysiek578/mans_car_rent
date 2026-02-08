package mans.car.rent.repositories;

import mans.car.rent.models.dtos.vehicles.cars.CarResponse;
import mans.car.rent.models.dtos.vehicles.motorcycles.MotorcycleResponse;
import mans.car.rent.models.entities.vehicles.Motorcycle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * @Author Karol Sochaj
 */
public interface MotorcycleRepository extends JpaRepository<Motorcycle, Long> {


    @Query(value = """
        SELECT new mans.car.rent.models.dtos.vehicles.cars.CarResponse(c.id, c.productionYear, c.make, c.model, c.color, c.engineSize, c.doorsCount, c.seatsCount) FROM Car c
            ORDER BY c.id
    """, countQuery = """
        SELECT COUNT(c) FROM Car c
    """)
    Page<CarResponse> findAllCars(Pageable pageable);

    @Query(value = """
        SELECT new mans.car.rent.models.dtos.vehicles.motorcycles.MotorcycleResponse(m.id, m.productionYear, m.make, m.model, m.color, m.engineSize, m.type) FROM Motorcycle m
            ORDER BY m.id
    """, countQuery = """
        SELECT COUNT(m) FROM Motorcycle m
    """)
    Page<MotorcycleResponse> findAllMotorcycle(Pageable pageable);

}


