package com.biblioteca.accesos.validation;
import jakarta.validation.Constraint; import jakarta.validation.Payload;
import java.lang.annotation.*;
@Documented
@Constraint(validatedBy=CodigoValidoValidator.class)
@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface CodigoValido {
 String message() default "El código debe tener 8 caracteres alfanuméricos y contener al menos un dígito.";
 Class<?>[] groups() default {};
 Class<? extends Payload>[] payload() default {};
}