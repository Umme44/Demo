package com.example.demo.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Section extends BaseEntity{
//    @Id
//    @GeneratedValue
//    private Integer id;
    private String name;
    private int sectionOrder;
@ManyToOne
@JoinColumn(name="course_id")
    private Course courses;
@OneToMany(mappedBy = "sections")
private List<Lecture> lectures;

}
