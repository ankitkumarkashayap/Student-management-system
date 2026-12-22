package com.example.ankit_kumar_relationship_mapping.Repository;

import com.example.ankit_kumar_relationship_mapping.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository  extends JpaRepository<User,Integer> {

}
