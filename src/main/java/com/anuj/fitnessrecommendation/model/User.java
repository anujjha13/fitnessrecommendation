package com.anuj.fitnessrecommendation.model;

import java.time.LocalDateTime;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import jakarta.persistence.CascadeType;


// @Getter
// @Setter
@Entity
@Data //will work as @Getter and @Setter both.
@NoArgsConstructor //when you don't require any argument constructor then you can use @NoArgsConstructor annotation to generate the no argument constructor. it is required by JPA to create the entity object when fetching the data from the database.
@AllArgsConstructor //when you require all argument constructor then you can use @AllArgsConstructor annotation to generate the all argument constructor. it is required when you want to create the entity object with all the fields.
@Builder //it will generate the builder pattern for the class. it is required when you want to create the entity object with some of the fields and not all the fields.
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String gender;
    // private double weight;
    // private double height;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<Activity> activities=new ArrayList<>();

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnore
    private List<Activity> recommendations=new ArrayList<>();
}
