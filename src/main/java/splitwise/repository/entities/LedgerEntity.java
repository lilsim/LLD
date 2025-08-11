package splitwise.repository.entities;

public class LedgerEntity {
    private String transactionId;
    private String createdAt;
    private String payerId;
    private String payeeId;
    private String description;
    private Double entryAmount;

    public LedgerEntity() {
        this.transactionId = "";
        this.createdAt = "";
        this.payerId = "";
        this.payeeId = "";
        this.description = "";
        this.entryAmount = 0.0;
    }

    public LedgerEntity(String transactionId, String createdAt, String payerId, String payeeId, String description, Double amount) {
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
       this.transactionId = transactionId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getEntryAmount() {
        return entryAmount;
    }

    public void setEntryAmount(Double entryAmount) {
        this.entryAmount = entryAmount;
    }

    public String getPayeeId() {
        return payeeId;
    }

    public void setPayeeId(String payeeId) {
        this.payeeId = payeeId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getPayerId() {
        return payerId;
    }

    public void setPayerId(String payerId) {
        this.payerId = payerId;
    }
}
