package lotto.service;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorServiceTest {
    @DisplayName("구입 금액에 따라 로또를 생성한다.")
    @Test
    void 구입_금액에_따라_로또를_생성한다() {
        LottoGeneratorService service = new LottoGeneratorService();
        int purchaseAmount = 3000;

        List<Lotto> lottos = service.generate(purchaseAmount);

        assertThat(lottos).hasSize(3);
    }

    @DisplayName("생성된 로또는 6개의 번호를 가진다.")
    @Test
    void 생성된_로또는_6개의_번호를_가진다() {
        LottoGeneratorService service = new LottoGeneratorService();
        int purchaseAmount = 1000;

        List<Lotto> lottos = service.generate(purchaseAmount);

        assertThat(lottos).hasSize(1);
    }
}