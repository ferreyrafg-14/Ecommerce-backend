package com.federico.Ecommerce.dto.request.User;
import com.federico.Ecommerce.enums.Rol;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDto {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3 , max = 30)
    @Pattern(regexp = "^\\p{L}+([ '\\-]\\p{L}+)*$",
            message = "Solo se permiten letras, espacios, apóstrofes y guiones")
    private String firstname;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 3 , max = 50)
    private String lastname;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 8, max = 16, message = "La contraseña debe tener entre 8 y 16 caracteres")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^\\w\\s]).*$",
            message = "La contraseña debe tener al menos una mayúscula, una minúscula, un número y un carácter especial"
    )
    private String password;


    private Rol role;

   @NotNull(message = "El dni es obligatorio")
   @Positive
   @Min(value = 1_000_000, message = "DNI inválido")
   @Max(value = 99_999_999, message = "DNI inválido")
    private Integer dni;

   @NotNull
    private LocalDate birth_date;
}
