package lotto.domain;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;

    private static final String ERROR_MINIMUM_AMOUNT = "[ERROR] 구입 금액은 1,000원 이상이어야 합니다.";
    private static final String ERROR_INVALID_UNIT = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";

    private final int amount;

    public PurchaseAmount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        validateMinimum(amount);
        validateUnit(amount);
    }

    private void validateMinimum(int amount) {
        if (amount < LOTTO_PRICE) {
            throw new IllegalArgumentException(ERROR_MINIMUM_AMOUNT);
        }
    }

    private void validateUnit(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_INVALID_UNIT);
        }
    }

    public int calculateLottoCount() {
        return amount / LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}