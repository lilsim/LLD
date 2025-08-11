package splitwise;

import splitwise.repository.dao.UserDao;
import splitwise.repository.entities.LedgerEntity;
import splitwise.repository.entities.UserEntity;
import splitwise.service.IUserService;
import splitwise.service.impl.UserServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter user name: ");
        String name = scanner.nextLine();

        System.out.print("Enter user email: ");
        String email = scanner.nextLine();

        System.out.print("Enter user age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        UserEntity newUser = new UserEntity();
        newUser.setUserName(name);

//        -------------------------------------

        LedgerEntity transactionEntity = new LedgerEntity();
        transactionEntity.setEntryAmount(100.0);
        System.out.println(transactionEntity.getEntryAmount());

//        ---------------------------------------
//        User creation flow
        UserDao userDao = new UserDao();
        IUserService userService = new UserServiceImpl(userDao);
        userService.createUser("bhai", "bhai@gmail.com", "simmi03", 22);
    }

}
