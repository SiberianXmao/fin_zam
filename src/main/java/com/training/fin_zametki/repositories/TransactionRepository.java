package com.training.fin_zametki.repositories;

import com.training.fin_zametki.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Integer> {
    List<Transaction> findByUserId(Integer userId);
    List<Transaction> findByUserIdAndDateBetween(Integer userId, Date from, Date to);
    List<Transaction> findByUserIdAndType(Integer userId, String type);
}
