package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoResponse;
import lotto.service.LottoGeneratorService;
import lotto.service.LottoStatisticsService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGeneratorService generatorService;
    private final LottoStatisticsService statisticsService;

    public LottoController(InputView inputView, OutputView outputView,
                            LottoGeneratorService generatorService,
                            LottoStatisticsService statisticsService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.generatorService = generatorService;
        this.statisticsService = statisticsService;
    }

    public static LottoController create() {
        return new LottoController(
                new InputView(),
                new OutputView(),
                new LottoGeneratorService(),
                new LottoStatisticsService()
        );
    }

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = generatorService.generate(purchaseAmount);
        outputView.printLottos(LottoResponse.from(lottos));

        WinningNumbers winningNumbers = readWinningNumbers();
        Map<LottoRank, Integer> statistics = statisticsService.calculateStatistics(lottos, winningNumbers);
        double profitRate = statisticsService.calculateProfitRate(purchaseAmount, statistics);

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
                Lotto winningLotto = new Lotto(numbers);
                int bonusNumber = inputView.readBonusNumber();
                return new WinningNumbers(winningLotto, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}