package com.training.fin_zametki.repositories;


import com.training.fin_zametki.models.Category;
import com.training.fin_zametki.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
        Optional<Category> findByName(String name);
        List<Category> findAllByUser(User user);
        Optional<Category> findByIdAndUser(Long id,User user);

}
