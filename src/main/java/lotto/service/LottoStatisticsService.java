package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoStatisticsService {

    public Map<LottoRank, Integer> calculateStatistics(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<LottoRank, Integer> statistics = new HashMap<>();
        for (Lotto lotto : lottos) {
            LottoRank rank = winningNumbers.match(lotto);
            statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
        }
        return statistics;
    }

    public double calculateProfitRate(PurchaseAmount purchaseAmount, Map<LottoRank, Integer> statistics) {
        int totalPrizeMoney = calculateTotalPrizeMoney(statistics);
        return (double) totalPrizeMoney / purchaseAmount.getAmount() * 100;
    }

    private int calculateTotalPrizeMoney(Map<LottoRank, Integer> statistics) {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }
}