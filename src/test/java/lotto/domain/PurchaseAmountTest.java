package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountTest {

    @DisplayName("구입 금액이 1,000원 미만이면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, 500, 999})
    void createByUnderMinimumAmount(int amount) {
        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
    }

    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {1500, 2300, 14500})
    void createByInvalidUnit(int amount) {
        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("구입 금액으로 로또 구매 개수를 계산한다")
    @Test
    void calculateLottoCount() {
        PurchaseAmount purchaseAmount = new PurchaseAmount(5000);

        assertThat(purchaseAmount.calculateLottoCount()).isEqualTo(5);
    }

    @DisplayName("구입 금액을 조회한다")
    @Test
    void getAmount() {
        PurchaseAmount purchaseAmount = new PurchaseAmount(3000);

        assertThat(purchaseAmount.getAmount()).isEqualTo(3000);
    }
}