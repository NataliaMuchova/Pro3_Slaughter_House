package via.pro3.slaughterhouse.registration;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AnimalRegistration(
        @NotNull LocalDate date,
        @Min(1) int weight,
        @NotBlank String registrationNumber,
        @NotBlank String origin
) {}