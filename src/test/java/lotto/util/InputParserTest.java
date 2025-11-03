package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputParserTest {

    @DisplayName("정수를 파싱한다")
    @Test
    void 정수를_파싱한다() {
        // given
        String input = "1000";

        // when
        int result = InputParser.parseInteger(input, "[ERROR] 숫자여야 합니다.");

        // then
        assertThat(result).isEqualTo(1000);
    }

    @DisplayName("정수 파싱 시 숫자가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "12.5", "1,000", ""})
    void 정수_파싱_시_숫자가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> InputParser.parseInteger(input, "[ERROR] 숫자여야 합니다."))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자여야 합니다.");
    }

    @DisplayName("음수를 파싱한다")
    @Test
    void 음수를_파싱한다() {
        // given
        String input = "-500";

        // when
        int result = InputParser.parseInteger(input, "[ERROR] 숫자여야 합니다.");

        // then
        assertThat(result).isEqualTo(-500);
    }

    @DisplayName("쉼표로 구분된 정수들을 파싱한다")
    @Test
    void 쉼표로_구분된_정수들을_파싱한다() {
        // given
        String input = "1,2,3,4,5,6";

        // when
        List<Integer> result = InputParser.parseIntegers(input, "[ERROR] 숫자 리스트여야 합니다.");

        // then
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("공백이 있는 쉼표로 구분된 정수들을 파싱한다")
    @Test
    void 공백이_있는_쉼표로_구분된_정수들을_파싱한다() {
        // given
        String input = " 1 , 2 , 3 , 4 , 5 , 6 ";

        // when
        List<Integer> result = InputParser.parseIntegers(input, "[ERROR] 숫자 리스트여야 합니다.");

        // then
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("정수 리스트 파싱 시 숫자가 아닌 값이 있으면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,abc,4", "1,2,,4", "1,2.5,3", "a,b,c"})
    void 정수_리스트_파싱_시_숫자가_아닌_값이_있으면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> InputParser.parseIntegers(input, "[ERROR] 숫자 리스트여야 합니다."))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자 리스트여야 합니다.");
    }

    @DisplayName("단일 숫자를 리스트로 파싱한다")
    @Test
    void 단일_숫자를_리스트로_파싱한다() {
        // given
        String input = "42";

        // when
        List<Integer> result = InputParser.parseIntegers(input, "[ERROR] 숫자 리스트여야 합니다.");

        // then
        assertThat(result).containsExactly(42);
    }

    @DisplayName("음수가 포함된 정수 리스트를 파싱한다")
    @Test
    void 음수가_포함된_정수_리스트를_파싱한다() {
        // given
        String input = "-1,2,-3,4";

        // when
        List<Integer> result = InputParser.parseIntegers(input, "[ERROR] 숫자 리스트여야 합니다.");

        // then
        assertThat(result).containsExactly(-1, 2, -3, 4);
    }
}