package pl.Koded.fintrix.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponseDto {
    private long id;
    private String fromIban;
    private String toIban;
    private BigDecimal amount;
    private String type;
    private String description;
    private LocalDateTime createdAt;

    public TransactionResponseDto() {}

    public TransactionResponseDto(Long id, String fromIban, String toIban, BigDecimal amount, String type, String description, LocalDateTime createdAt) {
        this.id = id;
        this.fromIban = fromIban;
        this.toIban = toIban;
        this.amount = amount;
        this.type = type;
        this.description = description;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFromIban() { return fromIban; }
    public void setFromIban(String fromIban) { this.fromIban = fromIban; }

    public String getToIban() { return toIban; }
    public void setToIban(String toIban) { this.toIban = toIban; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}
