package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "offices")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Office {
    @Id
    private int office_id ;
    @Column(nullable = false , length = 10)
    private String room ;
    private int floor ;
    @OneToOne(mappedBy = "office")
    private Instructor instructor ;
}
