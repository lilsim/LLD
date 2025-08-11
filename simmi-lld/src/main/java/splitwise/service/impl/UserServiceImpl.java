package splitwise.service.impl;

import splitwise.repository.dao.UserDao;
import splitwise.repository.entities.UserEntity;
import splitwise.service.IUserService;

import java.util.Optional;

public class UserServiceImpl implements IUserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public Optional<UserEntity> getUserByUserId(String userId) {
        return userDao.getUserByUserId(userId);
    }

    @Override
    public void createUser(String userId, String mail, String userName, int age) {
        if (validateIfUserIdExists(userId)) {
            System.out.println("user already exists");
            return;
        }
        UserEntity userEntity = constructUserEntity(userId, mail, userName, age);
        userDao.createUserInDb(userEntity);
    }

    private boolean validateIfUserIdExists(String userId) {
        Optional<UserEntity> optionalUserEntity = getUserByUserId(userId);
        return optionalUserEntity.isPresent();
    }

    private UserEntity  constructUserEntity(String userId, String mail, String userName, int age) {
        return new UserEntity(userId, mail, userName, age);
    }


}
