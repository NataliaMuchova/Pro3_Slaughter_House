package via.pro3.slaughterhouse.registration;

import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/animals", produces = MediaType.APPLICATION_JSON_VALUE)
public class AnimalController {

    private final AnimalRepository repo;

    public AnimalController(AnimalRepository repo) {
        this.repo = repo;
    }

    @PostConstruct
    public void init() {
        repo.createTableIfNotExists();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public AnimalRegistration register(@Valid @RequestBody AnimalRegistration req) {
        return repo.save(req);
    }

    @GetMapping("/{registrationNumber}")
    public ResponseEntity<AnimalRegistration> getByRegNo(@PathVariable String registrationNumber) {
        return repo.findByRegistrationNumber(registrationNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping(params = "date")
    public List<AnimalRegistration> byDate(@RequestParam("date") String date) {
        return repo.findByDate(LocalDate.parse(date));
    }

    @GetMapping(params = "origin")
    public List<AnimalRegistration> byOrigin(@RequestParam("origin") String origin) {
        return repo.findByOrigin(origin);
    }
}