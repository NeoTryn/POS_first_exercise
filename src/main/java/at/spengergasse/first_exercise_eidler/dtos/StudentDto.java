package at.spengergasse.first_exercise_eidler.dtos;

import at.spengergasse.first_exercise_eidler.enums.StudentStatusEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;
import java.util.List;

@Builder

public record StudentDto(
        @NotNull @Length(max = 14, min = 14)
        String studentRef,
        String studentFirstName,
        String studentLastName,
        String studentEmail,
        String companyName,
        String studentPhone,

        String streetNameHomeAddress,
        String houseNumberHomeAddress,
        String postalCodeHomeAddress,
        String cityNameHomeAddress,
        String countryCodeHomeAddress,

        String streetNameCorrespondenceAddress,
        String houseNumberCorrespondenceAddress,
        String postalCodeCorrespondenceAddress,
        String cityNameCorrespondenceAddress,
        String countryCodeCorrespondenceAddress,

        LocalDate registeredOn,
        StudentStatusEnum status,
        Boolean active,
        List<Long> notes
) {}