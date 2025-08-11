package splitwise.repository.dao;

import splitwise.repository.entities.UserEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDao {
    List<UserEntity> userEntityList;

    public UserDao() {
        userEntityList = new ArrayList<>();
    }

    /**
     * select * from UserEntity where userId = "simmi";
     * @param userId
     * @return
     */
    public Optional<UserEntity> getUserByUserId(String userId) {
        return userEntityList
                .stream()
                .filter(ele -> ele.getUserId().equals(userId))
                .findFirst();
    }

    public void createUserInDb(UserEntity userEntity) {
        userEntityList.add(userEntity);
    }

}
