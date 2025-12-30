package com.vbs.demo.repositiories;

import com.vbs.demo.models.Transaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface TransactionRepo extends JpaRepository<Transaction,Integer> {
    List<Transaction> findAllByUserId(int id);
}
