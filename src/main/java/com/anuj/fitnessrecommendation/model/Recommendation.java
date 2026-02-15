package com.anuj.fitnessrecommendation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.ForeignKey;
import org.hibernate.type.SqlTypes;
import com.fasterxml.jackson.annotation.JsonIgnore;


import org.hibernate.annotations.JdbcTypeCode;

@Entity
@Data //will work as @Getter and @Setter both.
@NoArgsConstructor //when you don't require any argument constructor then you can use @NoArgsConstructor annotation to generate the no argument constructor. it is required by JPA to create the entity object when fetching the data from the database.
@AllArgsConstructor //when you require all argument constructor then you can use @AllArgsConstructor annotation to generate the all argument constructor. it is required when you want to create the entity object with all the fields.
public class Recommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY) //when user loads its recomendation details then it will not load the user details and activity details to avoid circular reference issue. we can also use @JsonManagedReference and @JsonBackReference annotations to handle the circular reference issue.
    @JoinColumn(name = "user_id", nullable = false,foreignKey = @ForeignKey(name= "fk_recommendation_user"))
    @JsonIgnore
    private User user;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "activity_id", nullable = false,foreignKey = @ForeignKey(name= "fk_recommendation_activity"))
    @JsonIgnore
    private Activity activity;


    private String type;
    @Column(length = 2000)
    private String recommendation;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String> improvements;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String> suggestions;
    
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String> safety;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
