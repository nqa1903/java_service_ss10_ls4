package com.rikkeiedu.ss10_ls4.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity

@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor

public class Promotion {

    @Id

    @GeneratedValue(
            strategy=
                    GenerationType.IDENTITY
    )

    private Long id;

    private String code;

    @Min(1)

    @Max(100)

    private Integer discountPercent;

    private Boolean isActive;

}
