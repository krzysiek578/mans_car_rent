package mans.car.rent.controlers.rents;

import lombok.RequiredArgsConstructor;
import mans.car.rent.models.commands.rents.RentCreateCommand;
import mans.car.rent.models.dtos.rents.RentCreateResponse;
import mans.car.rent.services.rents.RentService;
import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * @Author Krzysztof Pilewski
 */
@RestController
@RequestMapping("api/v1/rents")
@RequiredArgsConstructor
public class RentController {

    private final RentService rentService;

    @PostMapping
    public ResponseEntity<RentCreateResponse> rent(@RequestBody RentCreateCommand command) {
        return ResponseEntity.status(Response.SC_CREATED).body(rentService.create(command));
    }

    @DeleteMapping("/{rentId}")
    public ResponseEntity<Void> rent(@PathVariable Long rentId) {
        rentService.delete(rentId);
        return ResponseEntity.ok().build();
    }



}
