package com.example.demo.models.embedded;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="address")
@Embeddable
public class Address implements Serializable {
    private String streetName;
    private String houseName;
    private String zipCode;
}
