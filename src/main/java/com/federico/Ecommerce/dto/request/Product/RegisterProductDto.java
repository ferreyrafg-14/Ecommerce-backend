package com.federico.Ecommerce.dto.request.Product;
import java.math.BigDecimal;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterProductDto {

    @Pattern(
            regexp = "^[a-zA-Z0-9ÁÉÍÓÚáéíóúÑñÜü .,+()/\\-]+$",
            message = "El nombre contiene caracteres no permitidos"
    )
    @NotBlank(message = "El nombre del producto es obligatorio")
    private String productName;

    @Pattern(
            regexp = "^[a-zA-Z0-9ÁÉÍÓÚáéíóúÑñÜüªº .,+()/\\-]+$",
            message = "La descripción contiene caracteres no permitidos"
    )
    @NotBlank(message = "La descripcion es obligatoria")
    private String description;

    @Positive
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private BigDecimal price;

    @Positive
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @NotBlank(message = "La URL de la imagen es obligatoria")
    private String imageUrl;

    @NotNull(message = "La categoria es obligatoria")
    private Integer categoryId;

    @NotNull
    private Integer brand_Id;



}