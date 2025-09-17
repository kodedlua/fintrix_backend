package pl.Koded.fintrix.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.Koded.fintrix.dto.TransactionRequestDto;
import pl.Koded.fintrix.dto.TransactionResponseDto;
import pl.Koded.fintrix.exception.AccountSearchException;
import pl.Koded.fintrix.exception.TransactionSearchException;
import pl.Koded.fintrix.exception.TransferException;
import pl.Koded.fintrix.exception.UserLoginException;
import pl.Koded.fintrix.model.Transaction;
import pl.Koded.fintrix.model.User;
import pl.Koded.fintrix.model.Account;
import pl.Koded.fintrix.repository.AccountRepository;
import pl.Koded.fintrix.repository.TransactionRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public TransactionResponseDto transfer(TransactionRequestDto request, String token) {
        User user = userService.getUserFromToken(token);

        Account fromAccount = accountRepository.findByIban(request.getFromIban()).orElseThrow(() -> new AccountSearchException("From account not found"));
        Account toAccount = accountRepository.findByIban(request.getToIban()).orElseThrow(() -> new AccountSearchException("From account not found"));

        if(!fromAccount.getUser().getId().equals(user.getId())) {
            throw new TransferException("Unauthorized to transfer from this account");
        }

        if(fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new TransferException("Insufficent balance");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(request.getAmount()));
        toAccount.setBalance(toAccount.getBalance().add(request.getAmount()));
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction tx = new Transaction();
        tx.setFromAccount(fromAccount);
        tx.setToAccount(toAccount);
        tx.setAmount(request.getAmount());
        tx.setType("TRANSFER");
        tx.setDescription(request.getDescription());

        transactionRepository.save(tx);

        return new TransactionResponseDto(tx.getId(), tx.getFromAccount() != null ? tx.getFromAccount().getIban() : null, tx.getToAccount() != null ? tx.getToAccount().getIban() : null, tx.getAmount(), tx.getType(), tx.getDescription(), tx.getCreatedAt());
    }

    public List<TransactionResponseDto> getTransactions(Long accountId, String token) {
        User user = userService.getUserFromToken(token);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountSearchException("Account not found"));

        if(!account.getUser().getId().equals(user.getId())) {
            throw new UserLoginException("Unauthorized");
        }

        return transactionRepository.findByFromAccountIdOrToAccountId(accountId, accountId).stream()
                .map(tx -> new TransactionResponseDto(tx.getId(), tx.getFromAccount() != null ? tx.getFromAccount().getIban() : null, tx.getToAccount() != null ? tx.getToAccount().getIban() : null, tx.getAmount(), tx.getType(), tx.getDescription(), tx.getCreatedAt()))
                .collect(Collectors.toList());
    }

    public TransactionResponseDto getTransaction(Long accountId, Long transactionId, String token) {
        User user = userService.getUserFromToken(token);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountSearchException("Account not found"));

        if(!account.getUser().getId().equals(user.getId())) {
            throw new UserLoginException("Unauthorized");
        }

        Transaction tx = transactionRepository.findById(transactionId).orElseThrow(() -> new TransactionSearchException("Transaction not found"));

        if((tx.getFromAccount() == null || !tx.getFromAccount().getId().equals(accountId)) && (tx.getToAccount() == null || !tx.getToAccount().getId().equals(accountId))) {
            throw new TransactionSearchException("Transaction does not belong to this account");
        }

        return new TransactionResponseDto(tx.getId(), tx.getFromAccount() != null ? tx.getFromAccount().getIban() : null, tx.getToAccount() != null ? tx.getToAccount().getIban() : null, tx.getAmount(), tx.getType(), tx.getDescription(), tx.getCreatedAt());
    }

}
