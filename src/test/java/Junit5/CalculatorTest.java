package Junit5;

import org.example.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;
import java.time.Duration;
public class CalculatorTest {

    private Calculator calculator;
    private Calculator NotNullcalculator;
    private static Calculator calculatorStatic;

    @BeforeAll
    static void beforeAll(){
        calculatorStatic = new Calculator();
        System.out.println("Creacion statica before all");
    }
    @BeforeEach
    public void setup() {
        calculator = new Calculator();
        System.out.println("Before each: Se ejecuta antes de cada test");
    }

    @AfterEach
    public void teardown() {
        calculator = null;
        System.out.println("After each: Se ejecuta después de cada test");
    }

    @Test
    public void calculatorNotNullTest() {
        assertNotNull(calculator, "Calculator no debe ser null");
        System.out.println("Test: Se ejecuta el test 1");
    }

    @Test
    public void calculatorNullTest() {
        calculator = null;
        assertNull(NotNullcalculator, "Calculator debe ser null");
    }

    @Test
    public void addTest() {
        calculator.sum(1, 2);
        System.out.println("Test: Se ejecuta el test 2");
    }

    @Test
    public void addAssertTest() {
        int expected = 5;
        int result = calculator.sum(2, 3);
        assertEquals(expected, result, "El resultado de la suma debe ser 5");
    }

    @Test
    public void addAssertTest2() {
        assertEquals(30, calculator.sum(10,20), "El resultado de la suma debe ser 30");
    }

    @Test
    public void assertTypesTest(){
        assertTrue(1==1);
        assertFalse(0==2);
        assertNull(NotNullcalculator);

        Calculator calculator1 = new Calculator();
        Calculator calculator2 = new Calculator();
        Calculator calculator3 = calculator1;

        assertSame(calculator1, calculator3);
        assertNotSame(calculator1, calculator2);

        assertEquals("Luis","Luis");
        assertEquals(1,1.3, 0.5);
    }

    @Test
    public void addValidInputExpectedTest(){
        assertEquals(30, calculator.sum(10,20), "El resultado debe de ser 30");
    }

    @Test
    public void subValidInputExpectedTest() {
        assertEquals(15, calculator.subtract(30, 15),
                "El resultado de la resta debe ser 15");
    }

    @Test
    public void divValidInputExpectedTest() {
        assertEquals(5, calculator.div(10, 2),
                "El resultado de la division debe ser 5");
    }

    @Test
    public void divInvalidInputExpectedTest() {
        assertThrows(ArithmeticException.class, () -> calculator.divByZero(10, 0),"Debe lanzar una excepcion de division por cero");
    }
    @Disabled("Test deshabilitado")
    @Test
    public void divideInvalidInputTest(){
    assertEquals(2, calculator.div(10,0), "El resultado de la division debe de ser 2");
    }

    @DisplayName("Muestra NombreConcreto")
    @Test
    public void displayNameTest(){
        assertEquals("Luis", "Luis");
    }
    @Test
    public void addAssertAllTest(){
        assertAll(
                () -> assertEquals(30, calculator.sum(10,20)),
                () -> assertEquals(25, calculator.sum(10,15))
        );
    }
    @Nested
    class AddTest{
        @Test
        public void addPositiveTest(){
            assertEquals(30, calculator.sum(10,20));
        }

        @Test
        public void addNegativeTest(){
            assertEquals(-30, calculator.sum(-10,-20));
        }
    }
    @ParameterizedTest
    @MethodSource("addProviderData")
    public void addParameterizedTest(int a, int b, int expected) {
        assertEquals(expected, calculator.sum(a, b));
    }

    private static Stream<Arguments> addProviderData(){
        return Stream.of(
                Arguments.of(10,20,30),
                Arguments.of(5,15,20)
        );
    }

    @Test
    public void timeOutTest(){
        assertTimeout(Duration.ofMillis(1500), () -> calculator.longTaskOperation(), "La operacion debe completarse en al menos 1000");
    }
}