package splitwise.repository.entities;

public class UserEntity {
    private String userId;
    private String userName;
    private String userEmailId;
    private Integer userAge;
    public UserEntity(){
        this.userId = "";
        this.userName = "";
        this.userEmailId = "";
        this.userAge = 0;
    }

    public UserEntity(String userId, String mail, String userName, int age) {
        this.userId = userId;
        this.userEmailId = mail;
        this.userName = userName;
        this.userAge = age;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserEmailId() {
        return userEmailId;
    }

    public void setUserEmailId(String userEmailId) {
        this.userEmailId = userEmailId;
    }

    public Integer getUserAge() {
        return userAge;
    }

    public void setUserAge(Integer userAge) {
        this.userAge = userAge;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
