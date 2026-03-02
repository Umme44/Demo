package com.example.demo.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Lecture  extends  BaseEntity{
//    @Id
//    @GeneratedValue
//    private Integer id;
    private String name;
    @ManyToOne
    @JoinColumn(name="section_id")
    private Section sections;
    @OneToOne
    @JoinColumn(name="lecture_id")
    private  Resource resources;
}
