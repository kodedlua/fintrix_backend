package pl.Koded.fintrix.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.Koded.fintrix.dto.AccountDto;
import pl.Koded.fintrix.exception.AccountSearchException;
import pl.Koded.fintrix.exception.UserLoginException;
import pl.Koded.fintrix.model.Account;
import pl.Koded.fintrix.model.User;
import pl.Koded.fintrix.repository.AccountRepository;
import pl.Koded.fintrix.repository.UserRepository;

import java.math.BigDecimal;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;


    public static final Random random = new Random();

    private String generateIban() {
        StringBuilder sb = new StringBuilder("PL");
        sb.append(String.format("%02d", random.nextInt(100)));
        for (int i = 0; i < 20; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public AccountDto createAccount(String token) {
        User user = userService.getUserFromToken(token);

        String iban;
        do {
            iban = generateIban();
        } while (accountRepository.findByIban(iban).isPresent());

        Account account = new Account();
        account.setUser(user);
        account.setIban(iban);
        account.setBalance(BigDecimal.ZERO);

        accountRepository.save(account);

        return new AccountDto(account.getId(), account.getIban(), account.getBalance(), account.getCreatedAt());
    }

    public List<AccountDto> listAccounts(String token) {
        User user = userService.getUserFromToken(token);
        return accountRepository.findByUserId(user.getId()).stream()
                .map(a -> new AccountDto(a.getId(), a.getIban(), a.getBalance(), a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    public AccountDto getAccount(Long accountId, String token) {
        User user = userService.getUserFromToken(token);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountSearchException("Account not found"));
        if(!account.getUser().getId().equals(user.getId())) {
            throw new AccountSearchException("Unauthorized");
        }
        return new AccountDto(account.getId(), account.getIban(), account.getBalance(), account.getCreatedAt());
    }

    public void deleteAccount(Long accountId, String token) {
        User user = userService.getUserFromToken(token);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountSearchException("Account not found"));
        if(!account.getUser().getId().equals(user.getId())) {
            throw new AccountSearchException("Unauthorized");
        }
        accountRepository.deleteById(accountId);
    }

    public String resolveIban(Long accountId, String token) {
        User user = userService.getUserFromToken(token);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new AccountSearchException("Account not found"));
        if(!account.getUser().getId().equals(user.getId())) {
            throw new AccountSearchException("Unauthorized");
        }
        return account.getIban();
    }


}
