package lotto.domain;

import java.util.List;

public class WinningNumbers {
    private static final String ERROR_DUPLICATE_BONUS = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        validateBonusNumber(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(List<Integer> numbers, int bonusNumber) {
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_BONUS);
        }
    }

    public LottoRank match(Lotto lotto) {
        int matchCount = lotto.countMatches(numbers);
        boolean bonusMatch = isBonusMatch(lotto, matchCount);
        return LottoRank.from(matchCount, bonusMatch);
    }

    private boolean isBonusMatch(Lotto lotto, int matchCount) {
        if (matchCount != 5) {
            return false;
        }
        return lotto.countMatches(List.of(bonusNumber)) == 1;
    }
}