package mans.car.rent.models.entities.vehicles;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;



/**
 * @Author Krzysztof Pilewski
 */
@Entity
@Getter
@Setter
@DiscriminatorValue(value = "car")
public class Car extends Vehicle {

    private int doorsCount;
    private int seatsCount;

}
