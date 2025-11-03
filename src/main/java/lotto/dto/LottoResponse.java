package lotto.dto;

import lotto.domain.Lotto;

import java.util.List;

public class LottoResponse {
    private final List<Integer> numbers;

    private LottoResponse(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static LottoResponse from(Lotto lotto) {
        return new LottoResponse(lotto.getNumbers());
    }

    public static List<LottoResponse> from(List<Lotto> lottos) {
        return lottos.stream()
                .map(LottoResponse::from)
                .toList();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}