package lotto.domain;

import java.util.List;

public class WinningNumbers {
    private static final String ERROR_DUPLICATE_BONUS = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    private static final String ERROR_BONUS_INVALID_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningNumbers(Lotto winningLotto, int bonusNumber) {
        validateBonusNumber(winningLotto.getNumbers(), bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(List<Integer> numbers, int bonusNumber) {
        validateBonusRange(bonusNumber);
        validateBonusDuplicate(numbers, bonusNumber);
    }

    private void validateBonusRange(int bonusNumber) {
        if (bonusNumber < Lotto.MIN_NUMBER || bonusNumber > Lotto.MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_BONUS_INVALID_RANGE);
        }
    }

    private void validateBonusDuplicate(List<Integer> numbers, int bonusNumber) {
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_BONUS);
        }
    }

    public LottoRank match(Lotto lotto) {
        int matchCount = lotto.countMatches(winningLotto.getNumbers());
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