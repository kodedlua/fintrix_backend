package pl.Koded.fintrix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.Koded.fintrix.dto.AccountDto;
import pl.Koded.fintrix.service.AccountService;

import java.util.List;

import static pl.Koded.fintrix.JwtUtil.extractToken;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        AccountDto account = accountService.createAccount(token);
        return ResponseEntity.ok(account);
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> listAccounts(@RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        List<AccountDto> accounts = accountService.listAccounts(token);
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        AccountDto account = accountService.getAccount(id, token);
        return ResponseEntity.ok(account);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        accountService.deleteAccount(id, token);
        return ResponseEntity.ok("Success");
    }

    @GetMapping("/resolve/{id}")
    public ResponseEntity<String> resolveIBAN(@PathVariable Long id, @RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        String iban = accountService.resolveIban(id, token);
        return ResponseEntity.ok(iban);
    }

}
