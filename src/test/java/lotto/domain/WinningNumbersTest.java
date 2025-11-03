package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {
    @DisplayName("보너스 번호가 1부터 45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 46;

        assertThatThrownBy(() -> new WinningNumbers(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;

        assertThatThrownBy(() -> new WinningNumbers(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또와 비교하여 등수를 판정한다 - 3개 일치")
    @Test
    void 로또와_비교하여_등수를_판정한다_3개_일치() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.FIFTH);
    }

    @DisplayName("로또와 비교하여 등수를 판정한다 - 5개 일치 + 보너스 일치")
    @Test
    void 로또와_비교하여_등수를_판정한다_5개_일치_보너스_일치() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        LottoRank rank = winningNumbers.match(lotto);

        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }
}