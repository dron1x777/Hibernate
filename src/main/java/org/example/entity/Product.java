package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Product {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "product"
    )
    @SequenceGenerator(
            name = "product_gen",
            sequenceName = "product",
            allocationSize = 1
    )
    Long id;
    String name;
    int duration;
    double price;
    String category;

    public Product(String category, int duration, String name, double price) {
        this.category = category;
        this.duration = duration;
        this.name = name;
        this.price = price;
    }
}
