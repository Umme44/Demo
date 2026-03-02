package com.example.demo.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Data
@Entity
public class Author extends BaseEntity{
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE,
//    generator = "author_sequence")
//    @SequenceGenerator(name="author_sequence",
//    sequenceName = "author_sequence",
//    allocationSize = 1)
//    private Integer id;
//    @Column(
//            name="f_name"
//            ,length = 35
//
//    )
    private String firstName;
    @Column(name = "l_name", length = 35)
    private String lastName;
    @Column(unique = true, nullable = false)
    private String email;
    private int age;
    @Column(
            updatable = false,
            nullable = true
    )
    private LocalDateTime createdAt;
    @Column(insertable = false)
    private LocalDateTime lastModifiedAt;
@ManyToMany(mappedBy = "authors")
    private List<Course> courses;
}
