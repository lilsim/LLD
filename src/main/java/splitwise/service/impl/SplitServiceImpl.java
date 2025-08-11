package splitwise.service.impl;

import splitwise.repository.dao.LedgerDao;
import splitwise.repository.dao.UserDao;
import splitwise.service.ISplitService;

import java.util.List;

public class SplitServiceImpl implements ISplitService {
    // Dependency Injection --> constructor injection precisely
    private final LedgerDao ledgerDao;
    private final UserDao userDao
    public SplitServiceImpl(LedgerDao ledgerDao, UserDao userDao) {
        this.ledgerDao = ledgerDao;
        this.userDao = userDao;
    }
    
    void addExpense(String payerId, Double totalAmount, List<String> users, SplitType splitType) {
        
    }

}
