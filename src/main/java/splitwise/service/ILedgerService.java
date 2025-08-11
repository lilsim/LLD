package splitwise.service;

import splitwise.repository.entities.LedgerEntity;
import java.time.LocalDateTime;
import java.util.Optional;

public interface ILedgerService {
    Optional<LedgerEntity> getLedgerByLedgerId(String transactionId);

    void createEntryInLedger(String transactionId, LocalDateTime epoch, String payerId, String payeeID, String description, Double amount);
}
