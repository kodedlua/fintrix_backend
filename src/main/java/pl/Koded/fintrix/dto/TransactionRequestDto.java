package pl.Koded.fintrix.dto;

import java.math.BigDecimal;

public class TransactionRequestDto {

    private String fromIban;
    private String toIban;
    private BigDecimal amount;
    private String description;

    public TransactionRequestDto(){}

    public String getFromIban() { return fromIban; }
    public void setFromIban(String fromIban) { this.fromIban = fromIban; }

    public String getToIban() { return toIban; }
    public void setToIban(String toIban) { this.toIban = toIban; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

}
