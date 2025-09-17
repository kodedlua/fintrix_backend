package pl.Koded.fintrix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.Koded.fintrix.model.Transaction;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFromAccountIdOrToAccountId(Long fromAccountId, Long toAccountId);
}
