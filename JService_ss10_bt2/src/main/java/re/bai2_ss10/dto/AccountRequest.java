package re.bai2_ss10.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AccountRequest {

    @NotNull
    private Long userId;

    @NotNull
    @Min(0)
    private Double balance;

    public Long getUserId() {
        return userId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}