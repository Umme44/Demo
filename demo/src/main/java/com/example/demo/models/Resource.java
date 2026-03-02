package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE
@Inheritance(strategy = InheritanceType.JOINED)

@SuperBuilder
//@DiscriminatorColumn(name="resource_type")
//@JsonTypeInfo(use=JsonTypeInfo.Id.NAME,property = "resource_type")
//@JsonSubTypes({
//    @JsonSubTypes.Type(value=Vedio.class, name="V"),
//    @JsonSubTypes.Type(value=Text.class, name="T"),
//    @JsonSubTypes.Type(value=File.class, name="F")
//})

public class Resource {
    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private int size;
    private String url;
    @OneToOne
    @JoinColumn(name="resource_id")
    private Lecture lectures;
}
