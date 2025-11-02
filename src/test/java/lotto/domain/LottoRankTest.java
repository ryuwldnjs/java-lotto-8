package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoRankTest {
    @DisplayName("3개 일치하면 5등이다.")
    @Test
    void 세개_일치하면_5등이다() {
        LottoRank rank = LottoRank.from(3, false);

        assertThat(rank).isEqualTo(LottoRank.FIFTH);
    }

    @DisplayName("4개 일치하면 4등이다.")
    @Test
    void 네개_일치하면_4등이다() {
        LottoRank rank = LottoRank.from(4, false);

        assertThat(rank).isEqualTo(LottoRank.FOURTH);
    }

    @DisplayName("5개 일치하면 3등이다.")
    @Test
    void 다섯개_일치하면_3등이다() {
        LottoRank rank = LottoRank.from(5, false);

        assertThat(rank).isEqualTo(LottoRank.THIRD);
    }

    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등이다.")
    @Test
    void 다섯개_일치하고_보너스_일치하면_2등이다() {
        LottoRank rank = LottoRank.from(5, true);

        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @DisplayName("6개 일치하면 1등이다.")
    @Test
    void 여섯개_일치하면_1등이다() {
        LottoRank rank = LottoRank.from(6, false);

        assertThat(rank).isEqualTo(LottoRank.FIRST);
    }

    @DisplayName("2개 이하로 일치하면 당첨되지 않는다.")
    @Test
    void 두개_이하_일치하면_당첨되지_않는다() {
        LottoRank rank = LottoRank.from(2, false);

        assertThat(rank).isEqualTo(LottoRank.NONE);
    }
}