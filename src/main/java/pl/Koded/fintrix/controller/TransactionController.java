package pl.Koded.fintrix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.Koded.fintrix.dto.TransactionRequestDto;
import pl.Koded.fintrix.dto.TransactionResponseDto;
import pl.Koded.fintrix.service.TransactionService;

import java.util.List;

import static pl.Koded.fintrix.JwtUtil.extractToken;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponseDto> transfer(@RequestBody TransactionRequestDto request, @RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        TransactionResponseDto tx = transactionService.transfer(request, token);
        return ResponseEntity.ok(tx);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<List<TransactionResponseDto>> getTransactions(@PathVariable Long accountId, @RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        List<TransactionResponseDto> txs = transactionService.getTransactions(accountId, token);
        return ResponseEntity.ok(txs);
    }

    @GetMapping("/{accountId}/{transactionId}")
    public ResponseEntity<TransactionResponseDto> getTransaction(@PathVariable Long accountId, @PathVariable Long transactionId, @RequestHeader("Authorization") String authHeader) {
        String token = extractToken(authHeader);
        TransactionResponseDto tx = transactionService.getTransaction(accountId, transactionId, token);
        return ResponseEntity.ok(tx);
    }

}
