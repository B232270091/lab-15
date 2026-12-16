package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    @DisplayName("multiply: нэг үржигдэхүүн тэг")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(9, 0));
    }

    @Test
    @DisplayName("multiply: нэг үржигдэхүүн сөрөг")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваалт")
    void divideExactly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг үр дүнг тэг рүү тасална")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: тэг хуваарьт алдаа гарна")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }

    @Test
    @DisplayName("divide: сөрөг хуваарьтай үр дүн тэг рүү тасарна")
    void divideNegativeDivisorTruncates() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("multiply: int-ийн хоёр хязгаарыг нэгээр үржүүлэх")
    void multiplyIntBoundsByOne() {
        assertEquals(Integer.MIN_VALUE, calc.multiply(Integer.MIN_VALUE, 1));
        assertEquals(Integer.MAX_VALUE, calc.multiply(Integer.MAX_VALUE, 1));
    }

    @Test
    @DisplayName("percentOf: бутархай хувийг буцаана")
    void percentOfReturnsFractionalPercentage() {
        assertEquals(12.5, calc.percentOf(1, 8), 1e-9);
    }

    @Test
    @DisplayName("percentOf: тэг хуваарьт 0.0 буцаана")
    void percentOfWithZeroDenominatorReturnsZero() {
        assertEquals(0.0, calc.percentOf(7, 0), 1e-9);
    }
}
