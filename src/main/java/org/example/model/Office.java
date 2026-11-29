package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "offices")
public class Office {
    @Id
    private int office_id ;
    @Column(nullable = false , length = 10)
    private String room ;
    private int floor ;
    @OneToOne(mappedBy = "office")
    private Instructor instructor ;
}
