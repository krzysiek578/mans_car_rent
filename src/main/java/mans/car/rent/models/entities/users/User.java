package mans.car.rent.models.entities.users;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import mans.car.rent.models.entities.PasswordHashConverter;
import mans.car.rent.models.entities.rents.Rent;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 * @Author Krzysztof Pilewski
 */
@Entity
@RequiredArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Convert(converter = PasswordHashConverter.class)
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @JoinTable(
            name = "USER_ROLES",
            joinColumns = @JoinColumn(name = "USER_ID")
    )
    @Column(name = "ROLE")
    private Set<String> roles = new HashSet<>();

    @OneToMany(mappedBy = "renter")
    private List<Rent> rents = new ArrayList<>();


}
