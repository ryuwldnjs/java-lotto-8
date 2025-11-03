package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoStatisticsServiceTest {
    private final LottoStatisticsService statisticsService = new LottoStatisticsService();

    @DisplayName("당첨 통계를 계산한다 - 여러 등수가 섞여있을 때")
    @Test
    void 당첨_통계를_계산한다_여러_등수가_섞여있을_때() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),   // 6개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),   // 5개 일치
                new Lotto(List.of(1, 2, 3, 4, 8, 9))    // 4개 일치
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 10);

        // when
        Map<LottoRank, Integer> statistics = statisticsService.calculateStatistics(lottos, winningNumbers);

        // then
        assertThat(statistics.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FOURTH)).isEqualTo(1);
    }

    @DisplayName("당첨 통계를 계산한다 - 모두 꽝일 때")
    @Test
    void 당첨_통계를_계산한다_모두_꽝일_때() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                new Lotto(List.of(13, 14, 15, 16, 17, 18))
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 10);

        // when
        Map<LottoRank, Integer> statistics = statisticsService.calculateStatistics(lottos, winningNumbers);

        // then
        assertThat(statistics.get(LottoRank.NONE)).isEqualTo(2);
    }

    @DisplayName("당첨 통계를 계산한다 - 2등 당첨")
    @Test
    void 당첨_통계를_계산한다_2등_당첨() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 10))  // 5개 일치 + 보너스 일치
        );
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, 10);

        // when
        Map<LottoRank, Integer> statistics = statisticsService.calculateStatistics(lottos, winningNumbers);

        // then
        assertThat(statistics.get(LottoRank.SECOND)).isEqualTo(1);
    }

    @DisplayName("수익률을 계산한다 - 이익이 날 때")
    @Test
    void 수익률을_계산한다_이익이_날_때() {
        // given
        PurchaseAmount purchaseAmount = new PurchaseAmount(1000);
        Map<LottoRank, Integer> statistics = Map.of(
                LottoRank.FOURTH, 1  // 50,000원
        );

        // when
        double profitRate = statisticsService.calculateProfitRate(purchaseAmount, statistics);

        // then
        assertThat(profitRate).isEqualTo(5000.0);  // 50,000 / 1,000 * 100 = 5000%
    }

    @DisplayName("수익률을 계산한다 - 손실일 때")
    @Test
    void 수익률을_계산한다_손실일_때() {
        // given
        PurchaseAmount purchaseAmount = new PurchaseAmount(10000);
        Map<LottoRank, Integer> statistics = Map.of(
                LottoRank.FIFTH, 1  // 5,000원
        );

        // when
        double profitRate = statisticsService.calculateProfitRate(purchaseAmount, statistics);

        // then
        assertThat(profitRate).isEqualTo(50.0);  // 5,000 / 10,000 * 100 = 50%
    }

    @DisplayName("수익률을 계산한다 - 당첨 없을 때")
    @Test
    void 수익률을_계산한다_당첨_없을_때() {
        // given
        PurchaseAmount purchaseAmount = new PurchaseAmount(5000);
        Map<LottoRank, Integer> statistics = Map.of(
                LottoRank.NONE, 5
        );

        // when
        double profitRate = statisticsService.calculateProfitRate(purchaseAmount, statistics);

        // then
        assertThat(profitRate).isEqualTo(0.0);
    }

    @DisplayName("수익률을 계산한다 - 여러 등수 당첨")
    @Test
    void 수익률을_계산한다_여러_등수_당첨() {
        // given
        PurchaseAmount purchaseAmount = new PurchaseAmount(5000);
        Map<LottoRank, Integer> statistics = Map.of(
                LottoRank.FIFTH, 2,   // 5,000 * 2 = 10,000
                LottoRank.FOURTH, 1,  // 50,000 * 1 = 50,000
                LottoRank.NONE, 2     // 0
        );
        // 총 당첨금: 60,000원

        // when
        double profitRate = statisticsService.calculateProfitRate(purchaseAmount, statistics);

        // then
        assertThat(profitRate).isEqualTo(1200.0);  // 60,000 / 5,000 * 100 = 1200%
    }
}