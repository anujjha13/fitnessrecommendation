package com.anuj.fitnessrecommendation.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import jakarta.persistence.CascadeType;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data //will work as @Getter and @Setter both.
@NoArgsConstructor //when you don't require any argument constructor then you can use @NoArgsConstructor annotation to generate the no argument constructor. it is required by JPA to create the entity object when fetching the data from the database.
@AllArgsConstructor //when you require all argument constructor then you can use @AllArgsConstructor annotation to generate the all argument constructor. it is required when you want to create the entity object with all the fields.
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false,foreignKey = @ForeignKey(name= "fk_activity_user")) // to establish the relationship between User and Activity entities. we can use @ManyToOne annotation to establish the relationship between User and Activity entities. but for simplicity we can just store the user id in the activity entity and fetch the user details when needed.
    @JsonIgnore //Use for ignoring the user details in the activity response to avoid circular reference when fetching the activity details. we can also use @JsonManagedReference and @JsonBackReference annotations to handle the circular reference issue.
    private User user; // we can use @ManyToOne annotation to establish the relationship between User and Activity entities. but for simplicity we can just store the user id in the activity entity and fetch the user details when needed.
    
    @Enumerated(EnumType.STRING)
    private ActivityType activityType; //why to yse Enumerated to store the enum as string in the database instead of ordinal? because if we add new enum value in the middle then it will change the ordinal values of all the existing enum values and it will cause data inconsistency in the database. by using string we can avoid this issue.
    
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private Map<String,Object> additionalMetrics; // to store any additional metrics related to the activity like distance, pace, etc. we can use a map to store the key-value pairs of the metrics. we can also use a separate table to store the metrics if we want to have a more structured approach.
    private Integer caloriesBurned;
    private Integer duration; 
    private LocalDateTime startTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "activity",cascade = CascadeType.ALL,orphanRemoval = true )
    @JsonIgnore
    private List<Recommendation> recommendations=new ArrayList<>(); // to store the recommendations related to the activity. we
}
