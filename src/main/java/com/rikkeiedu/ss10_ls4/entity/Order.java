package com.rikkeiedu.ss10_ls4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity

@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor

@Table(name="orders")

public class Order {

    @Id

    @GeneratedValue(
            strategy=
                    GenerationType.IDENTITY
    )

    private Long id;

    private Double totalAmount;

    private Double discountAmount;

    private Double finalAmount;

}
