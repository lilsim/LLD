package splitwise.model;

public class PercentageExpenseRequest {
    private String userId;
    private Double percentageSplit;

    public PercentageExpenseRequest(String u2, double v) {

    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Double getPercentageSplit() {
        return percentageSplit;
    }

    public void setPercentageSplit(Double percentageSplit) {
        this.percentageSplit = percentageSplit;
    }
}
