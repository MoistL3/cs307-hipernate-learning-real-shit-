package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;

import java.util.HashSet;
import java.util.Objects;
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
    private Integer id;
    @Column(nullable = false , length = 50)
    private String title ;
    private int credit_hours;
    @ManyToOne
    @JoinColumn(name = "id")
    private Instructor instructor ;
    @ManyToMany(mappedBy = "courses")
    private Set<Student> students = new HashSet<>() ;


    @Override
    public  boolean equals(Object o ){
        if(! (o instanceof  Course)) return false ;
        if(((Course) o).id == null || this.id == null) return false ;
        return Objects.equals(id ,((Course) o).id) ;
    }

    @Override
    public int hashCode() {
        return this.id != null ? Objects.hash(id) : getClass().hashCode();
    }
}
