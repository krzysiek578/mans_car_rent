package mans.car.rent.models.entities.vehicles;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author Krzysztof Pilewski
 */
@Entity
@Getter
@Setter
@DiscriminatorValue(value = "motorcycle")
public class Motorcycle extends Vehicle {

    @Enumerated(EnumType.STRING)
    private MotorcycleType type;

}
