package splitwise.model;

import splitwise.service.impl.SplitType;

import java.util.List;

public class AddExpenseRequest {

    private String payerId;
    private Integer numberOfUsers;
    private Double totalAmount;
    private List<String> users;
    private SplitType splitType;
    private List<PercentageExpenseRequest> percentageExpenseRequests;

    public AddExpenseRequest(List<PercentageExpenseRequest> percentageExpenseRequests) {
        this.percentageExpenseRequests = percentageExpenseRequests;
    }

    public String getPayerId() {
        return payerId;
    }

    public void setPayerId(String payerId) {
        this.payerId = payerId;
    }

    public Integer getNumberOfUsers() {
        return numberOfUsers;
    }

    public void setNumberOfUsers(Integer numberOfUsers) {
        this.numberOfUsers = numberOfUsers;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<String> getUsers() {
        return users;
    }

    public void setUsers(List<String> users) {
        this.users = users;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public void setSplitType(SplitType splitType) {
        this.splitType = splitType;
    }

    public List<PercentageExpenseRequest> getPercentageExpenseRequests() {
        return percentageExpenseRequests;
    }

    public void setPercentageExpenseRequests(List<PercentageExpenseRequest> percentageExpenseRequests) {
        this.percentageExpenseRequests = percentageExpenseRequests;
    }
}
