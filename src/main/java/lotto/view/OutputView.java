package lotto.view;

import lotto.domain.LottoRank;
import lotto.dto.LottoResponse;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

public class OutputView {
    private static final String PURCHASE_COUNT_FORMAT = "%d개를 구매했습니다.";
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String STATISTICS_DIVIDER = "---";
    private static final String RANK_FORMAT_WITHOUT_BONUS = "%d개 일치 (%s원) - %d개";
    private static final String RANK_FORMAT_WITH_BONUS = "%d개 일치, 보너스 볼 일치 (%s원) - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";
    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("#,###");

    public void printLottos(List<LottoResponse> lottoResponses) {
        System.out.println();
        System.out.println(String.format(PURCHASE_COUNT_FORMAT, lottoResponses.size()));
        lottoResponses.forEach(response -> printLotto(response.getNumbers()));
    }

    public void printStatistics(Map<LottoRank, Integer> statistics, double profitRate) {
        System.out.println();
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_DIVIDER);
        printRankStatistics(statistics);
        printProfitRate(profitRate);
    }

    private void printLotto(List<Integer> numbers) {
        System.out.println(numbers);
    }

    private void printRankStatistics(Map<LottoRank, Integer> statistics) {
        printRank(LottoRank.FIFTH, statistics);
        printRank(LottoRank.FOURTH, statistics);
        printRank(LottoRank.THIRD, statistics);
        printRank(LottoRank.SECOND, statistics);
        printRank(LottoRank.FIRST, statistics);
    }

    private void printRank(LottoRank rank, Map<LottoRank, Integer> statistics) {
        int count = statistics.getOrDefault(rank, 0);
        String formattedMoney = MONEY_FORMAT.format(rank.getPrizeMoney());

        if (rank.isBonusMatch()) {
            System.out.println(String.format(
                    RANK_FORMAT_WITH_BONUS,
                    rank.getMatchCount(),
                    formattedMoney,
                    count
            ));
            return;
        }
        System.out.println(String.format(
                RANK_FORMAT_WITHOUT_BONUS,
                rank.getMatchCount(),
                formattedMoney,
                count
        ));
    }

    private void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}