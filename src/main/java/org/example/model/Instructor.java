package org.example.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "instructors")
public class Instructor {
    @Id
    private int instructor_id ;
    @Column(nullable = false , length = 30)
    private String name ;
    @OneToOne
    @JoinColumn(name = "office_id" , unique = true)
    private int office_id ;
    @OneToMany(mappedBy = "instructor")
    List<Course> courses = new ArrayList<>();
}
