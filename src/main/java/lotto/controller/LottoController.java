package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoResponse;
import lotto.service.LottoGeneratorService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGeneratorService generatorService;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.generatorService = new LottoGeneratorService();
    }

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = generatorService.generate(purchaseAmount);
        outputView.printLottos(convertToResponses(lottos));

        WinningNumbers winningNumbers = readWinningNumbers();
        Map<LottoRank, Integer> statistics = calculateStatistics(lottos, winningNumbers);
        double profitRate = calculateProfitRate(purchaseAmount, statistics);

        outputView.printStatistics(statistics, profitRate);
    }

    private PurchaseAmount readPurchaseAmount() {
        while (true) {
            try {
                int amount = inputView.readPurchaseAmount();
                return new PurchaseAmount(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                List<Integer> numbers = inputView.readWinningNumbers();
                int bonusNumber = inputView.readBonusNumber();
                return new WinningNumbers(numbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<LottoResponse> convertToResponses(List<Lotto> lottos) {
        return lottos.stream()
                .map(lotto -> new LottoResponse(lotto.getNumbers()))
                .toList();
    }

    private Map<LottoRank, Integer> calculateStatistics(List<Lotto> lottos, WinningNumbers winningNumbers) {
        Map<LottoRank, Integer> statistics = new HashMap<>();
        for (Lotto lotto : lottos) {
            LottoRank rank = winningNumbers.match(lotto);
            statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
        }
        return statistics;
    }

    private double calculateProfitRate(PurchaseAmount purchaseAmount, Map<LottoRank, Integer> statistics) {
        int totalPrizeMoney = calculateTotalPrizeMoney(statistics);
        return (double) totalPrizeMoney / purchaseAmount.getAmount() * 100;
    }

    private int calculateTotalPrizeMoney(Map<LottoRank, Integer> statistics) {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }
}