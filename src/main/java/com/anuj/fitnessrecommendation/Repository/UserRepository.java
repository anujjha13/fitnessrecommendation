package com.anuj.fitnessrecommendation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.anuj.fitnessrecommendation.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, String>{ //String is type of primary key of User entity. we can also use other types like Long, Integer etc. but in our case we are using UUID as primary key which is of type String.

}
