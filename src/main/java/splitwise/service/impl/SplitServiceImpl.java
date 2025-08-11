package splitwise.service.impl;

import splitwise.model.AddExpenseRequest;
import splitwise.model.PercentageExpenseRequest;
import splitwise.repository.dao.LedgerDao;
import splitwise.repository.dao.UserDao;
import splitwise.service.ISplitService;

import java.util.List;

public class SplitServiceImpl implements ISplitService {
    // Dependency Injection --> constructor injection precisely
    private final LedgerDao ledgerDao;
    private final UserDao userDao;

    public SplitServiceImpl(LedgerDao ledgerDao, UserDao userDao) {
        this.ledgerDao = ledgerDao;
        this.userDao = userDao;
    }

    public void splitExpense(AddExpenseRequest expenseRequest) {
        if (expenseRequest == null || expenseRequest.getSplitType() == null) {
            throw new IllegalArgumentException("SplitType or request cannot be null");
        }
        String payerId = expenseRequest.getPayerId();
        SplitType splitType = expenseRequest.getSplitType();
        Double totalAmount = expenseRequest.getTotalAmount();
        Integer numberOfUsers = expenseRequest.getNumberOfUsers();
        List<String> users = expenseRequest.getUsers();
        List<PercentageExpenseRequest> percentageExpenseRequests = expenseRequest.getPercentageExpenseRequests();

        if (splitType == SplitType.EQUAL) {
            splitExpenseEqual(totalAmount, numberOfUsers, users);
        } else if (splitType == SplitType.PERCENT) {
            splitExpensePercent(payerId, totalAmount, numberOfUsers, users, percentageExpenseRequests);
        }
    }

    private void splitExpenseEqual(Double totalAmount, Integer numberOfUsers, List<String> users) {
        double dividedAmount = totalAmount / numberOfUsers;
        for (String user : users) {
            System.out.println(user + " has to pay " + dividedAmount);
        }
    }
    public void splitExpensePercent(String payerId, Double totalAmount, Integer numberOfUsers, List<String> users, List<PercentageExpenseRequest> percentageExpenseRequests) {
        for (PercentageExpenseRequest request : percentageExpenseRequests) {
            double amountOwed = (request.getPercentageSplit() / 100) * totalAmount;
            System.out.println(request.getUserId() + " owes " + payerId + " " + amountOwed);
        }
    }

}
