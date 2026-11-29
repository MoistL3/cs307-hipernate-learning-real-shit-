package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
@Check(constraints ="credit_hours>0")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Course{
    @Id
    private int course_id;
    @Column(nullable = false , length = 50)
    private String title ;
    private int credit_hours;
    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor ;
    @ManyToMany(mappedBy = "courses")
    private Set<Student> students = new HashSet<>() ;
}
