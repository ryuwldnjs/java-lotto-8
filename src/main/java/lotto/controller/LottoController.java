package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoResponse;
import lotto.service.LottoGeneratorService;
import lotto.util.InputParser;
import lotto.util.InputValidator;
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
        int purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = generatorService.generate(purchaseAmount);
        outputView.printLottos(convertToResponses(lottos));

        WinningNumbers winningNumbers = readWinningNumbers();
        Map<LottoRank, Integer> statistics = calculateStatistics(lottos, winningNumbers);
        double profitRate = calculateProfitRate(purchaseAmount, statistics);

        outputView.printStatistics(statistics, profitRate);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                String input = inputView.readPurchaseAmount();
                int amount = InputParser.parseInteger(input, "[ERROR] 구입 금액은 숫자여야 합니다.");
                InputValidator.validate(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers readWinningNumbers() {
        while (true) {
            try {
                String numbersInput = inputView.readWinningNumbers();
                List<Integer> numbers = InputParser.parseIntegers(numbersInput, "[ERROR] 로또 번호는 숫자여야 합니다.");

                String bonusInput = inputView.readBonusNumber();
                int bonusNumber = InputParser.parseInteger(bonusInput, "[ERROR] 보너스 번호는 숫자여야 합니다.");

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

    private double calculateProfitRate(int purchaseAmount, Map<LottoRank, Integer> statistics) {
        int totalPrizeMoney = calculateTotalPrizeMoney(statistics);
        return (double) totalPrizeMoney / purchaseAmount * 100;
    }

    private int calculateTotalPrizeMoney(Map<LottoRank, Integer> statistics) {
        return statistics.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }
}