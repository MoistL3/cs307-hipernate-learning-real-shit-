package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instructors")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Instructor {
    @Id
    private int id ;
    @Column(nullable = false , length = 30)
    private String name ;
    @OneToOne
    @JoinColumn(name = "id" , unique = true)
    private Office office ;
    @OneToMany(mappedBy = "instructor")
    List<Course> courses = new ArrayList<>();
}
