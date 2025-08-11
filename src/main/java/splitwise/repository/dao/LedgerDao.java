package splitwise.repository.dao;

import splitwise.repository.entities.LedgerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class LedgerDao {
    List<LedgerEntity> ledgerEntityList;
    public LedgerDao() {
        ledgerEntityList = new ArrayList<>();
    }
    public Optional<LedgerEntity> getLedgerByID(String transactionId) {
        return ledgerEntityList
                .stream()
                .filter(ele -> ele.getTransactionId().equals(transactionId))
                .findFirst();
    }
    public void createLedgerInDb(LedgerEntity ledgerEntity) {
        ledgerEntityList.add(ledgerEntity);
    }
}
