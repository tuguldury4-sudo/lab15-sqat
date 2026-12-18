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
    @DisplayName("multiply: хоёр эерэг тоо")
    void multiplyPositive() {
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(Integer.MAX_VALUE, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг ба эерэг тоо")
    void multiplyNegative() {
        assertEquals(-24, calc.multiply(-6, 4));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваалт")
    void divideEvenly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг бүхэл хуваалт тэг рүү тайрагдана")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: эерэг үлдэгдэлтэй хуваалт тэг рүү тайрагдана")
    void dividePositiveTruncatesTowardZero() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: тэгт хуваахад exception")
    void divideByZeroThrows() {
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @Test
    @DisplayName("percentOf: хэсгийг нийтэд харьцуулж хувь тооцно")
    void percentOfCalculatesRatio() {
        assertEquals(12.5, calc.percentOf(25, 200));
    }

    @Test
    @DisplayName("percentOf: нийт тэг бол 0 буцаана")
    void percentOfZeroTotalReturnsZero() {
        assertEquals(0.0, calc.percentOf(25, 0));
    }
}
