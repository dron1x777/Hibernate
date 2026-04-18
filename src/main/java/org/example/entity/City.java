package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "cities")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class City {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "city"
    )
    @SequenceGenerator(
            name = "product_gen",
            sequenceName = "city",
            allocationSize = 1
    )
     Long id;
     String name;
     String country;
     int population;

    public City(String country,  String name, int population) {
        this.country = country;
        this.name = name;
        this.population = population;
    }
}
