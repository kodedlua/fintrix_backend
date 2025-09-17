package pl.Koded.fintrix.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountDto {

    private Long id;
    private String iban;
    private BigDecimal balance;
    private LocalDateTime createdAt;

    public AccountDto() {}

    public AccountDto(Long id, String iban, BigDecimal balance, LocalDateTime createdAt) {
        this.id = id;
        this.iban = iban;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}
