package splitwise;

import splitwise.model.PercentageExpenseRequest;
import splitwise.repository.dao.LedgerDao;
import splitwise.repository.dao.UserDao;
import splitwise.repository.entities.LedgerEntity;
import splitwise.repository.entities.UserEntity;
import splitwise.service.IUserService;
import splitwise.service.impl.SplitServiceImpl;
import splitwise.service.impl.UserServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LedgerDao ledgerDao = null;
        UserDao userDao = null;

        // Service object
        SplitServiceImpl splitService = new SplitServiceImpl(null, null);

        String payerId = "U1";
        Double totalAmount = 1000.0;
        List<String> users = List.of("U1", "U2", "U3");
        Integer numberOfUsers = users.size();


        List<PercentageExpenseRequest> percentageExpenseRequests = List.of(
                new PercentageExpenseRequest("U2", 40.0),
                new PercentageExpenseRequest("U3", 60.0)
        );

        // Method call
        splitService.splitExpensePercent(
                payerId,
                totalAmount,
                numberOfUsers,
                users,
                percentageExpenseRequests
        );

    }

}
