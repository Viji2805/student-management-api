package com.workshop.studentmanagement1;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentDTO {
    @NotBlank
    private String name;
    @Email
    private String email;
    @NotNull
    @Min(18)
    @Max(60)
    private Integer age;
    @NotBlank
    private String course;
}
