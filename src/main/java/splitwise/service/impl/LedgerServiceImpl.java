package splitwise.service.impl;

import java.time.LocalDateTime;
import splitwise.repository.dao.LedgerDao;
import splitwise.repository.entities.LedgerEntity;
import splitwise.repository.entities.UserEntity;
import splitwise.service.ILedgerService;

import java.util.Optional;

public class LedgerServiceImpl implements ILedgerService {

    private final LedgerDao ledgerDao;

    public LedgerServiceImpl(LedgerDao ledgerDao) {
        this.ledgerDao = ledgerDao;
    }

    @Override
    public Optional<LedgerEntity> getLedgerByLedgerId(String transactionId) {
        return ledgerDao.getLedgerByID(transactionId);
    }

    @Override
    public void createEntryInLedger(String transactionId, LocalDateTime epoch, String payerId, String payeeId, String description, Double amount) {
        if (validateIfTransactionExists(transactionId)) {
            System.out.println("Ledger already exists for this transaction");
            return;
        }

        String createdAt = LocalDateTime.now().toString(); // current timestamp
        LedgerEntity ledgerEntity = constructLedgerEntity(transactionId, createdAt, payerId, payeeId, description, amount);
        ledgerDao.createLedgerInDb(ledgerEntity);
    }

    private boolean validateIfTransactionExists(String transactionId) {
        Optional<LedgerEntity> optionalLedgerEntity = getLedgerByLedgerId(transactionId);
        return optionalLedgerEntity.isPresent();
    }

    private LedgerEntity constructLedgerEntity(String transactionId, String createdAt, String payerId, String payeeId, String description, Double amount) {
        return new LedgerEntity(transactionId, createdAt, payerId, payeeId, description, amount);
    }
}