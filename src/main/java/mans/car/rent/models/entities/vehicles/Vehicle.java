package mans.car.rent.models.entities.vehicles;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import mans.car.rent.models.entities.rents.Rent;

import java.util.HashSet;
import java.util.Set;

/**
 * @Author Krzysztof Pilewski
 */
@Entity
@Getter
@Setter
@DiscriminatorColumn(name = "discriminator")
@Table(name = "vehicle")
public abstract class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    private int productionYear;
    private String make;
    private String model;
    private String color;
    private int engineSize;

    @OneToMany(mappedBy = "vehicle")
    private Set<Rent> rents = new HashSet<>();


}
