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
    private String firstname;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 3 , max = 50)
    private String lastname;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 8 ,  max = 16 , message = "La contraseña debe tener al menos 8 caracteres")
    private String password;


    private Rol role;

   @NotNull(message = "El dni es obligatorio")
   @Positive
    private Integer dni;

   @NotNull
    private LocalDate birth_date;
}
