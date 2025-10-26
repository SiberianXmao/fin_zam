package com.training.fin_zametki.repositories;


import com.training.fin_zametki.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User> findByEmail(String email);
    Optional<User> findUsersById(Integer id);;
    boolean existsByEmail(String email);
    
}
