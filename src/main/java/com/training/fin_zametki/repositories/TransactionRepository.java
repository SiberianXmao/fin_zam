package com.training.fin_zametki.repositories;

import com.training.fin_zametki.models.Transaction;
import com.training.fin_zametki.models.TransactionType;
import com.training.fin_zametki.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long>, JpaSpecificationExecutor<Transaction> {

    List<Transaction> findAllByUser(User user);
    Optional<Transaction> findAllByIdAndUser(Long id, User user);

    List<Transaction> findAllByUserAndAmountBetween(User user, Double minAmount, Double maxAmount);
    List<Transaction> findAllByUserAndType(User user, TransactionType type);

    List<Transaction> findAllByUserAndDateBetween(User user, LocalDate from, LocalDate to);


}
