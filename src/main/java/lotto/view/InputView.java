package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.InputParser;

import java.util.List;

public class InputView {
    private static final String PURCHASE_AMOUNT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";

    public int readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_MESSAGE);
        return InputParser.parseInteger(Console.readLine(), "[ERROR] 구입 금액은 숫자여야 합니다.");
    }

    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println(WINNING_NUMBERS_MESSAGE);
        return InputParser.parseIntegers(Console.readLine(), "[ERROR] 로또 번호는 숫자여야 합니다.");
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println(BONUS_NUMBER_MESSAGE);
        return InputParser.parseInteger(Console.readLine(), "[ERROR] 보너스 번호는 숫자여야 합니다.");
    }
}