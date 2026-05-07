package mockito;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidNumberTest {

    private ValidNumber validNumber;

    @BeforeEach
    void setUp() {
        validNumber = new ValidNumber();
    }

    @AfterEach
    void tearDown() {
        validNumber = null;
    }

    @Test
    public void checkTest() {
        assertEquals(true, validNumber.check(5));
    }

    @Test
    public void checkNegativeTest() {
        assertEquals(false, validNumber.check(-5));
    }

    @Test
    public void checkStringTest() {
        assertEquals(false, validNumber.check("5"));
    }

    @Test
    public void checkZeroTest() {
        assertEquals(true, validNumber.checkZero(1));
    }

    @Test
    public void checkZeroBTest() {
        assertThrows(ArithmeticException.class, () -> validNumber.checkZero(0));
    }

    @Test
    public void createAddMethodTest() {

        assertEquals(3, validNumber.add(1, 2));

    }

    @Test
    public void doubleToIntTest() {

        assertEquals(5, validNumber.doubleToInt(5.555));

    }

    @Test
    public void doubleToIntErrorTest() {

        assertEquals(5, validNumber.doubleToInt("5.555"));

    }
}