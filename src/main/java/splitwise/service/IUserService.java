package splitwise.service;

import splitwise.repository.entities.UserEntity;

import java.util.Optional;

public interface IUserService {
    Optional<UserEntity> getUserByUserId(String userId);

    void createUser(String userId, String mail, String userName, int age);

    interface ISplitService {
    }
}
