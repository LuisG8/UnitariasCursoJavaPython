package mockito;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import org.mockito.invocation.InvocationOnMock;



import org.mockito.stubbing.Answer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


import static org.mockito.BDDMockito.given;


public class AddTest {
    @InjectMocks
    private Add add;
    @Mock
    private ValidNumber validNumber;
    @Mock
    private Print print;

    @BeforeEach
    void setUp() {
        validNumber = mock(ValidNumber.class);
    }
    @Test
    public void addTest() {
        when(validNumber.check(3)).thenReturn(true);
        when(validNumber.check("a")).thenReturn(false);

        boolean checkNumber = validNumber.check(3);
        assertTrue(checkNumber);

        when(validNumber.check("a")).thenReturn(false);
        checkNumber = validNumber.check("a");
        assertFalse(checkNumber);
    }

    @Test
    public void addMockExceptionTest() {
        when(validNumber.checkZero(0)).thenThrow(new ArithmeticException("No se aceptan ceros"));

        Exception exception = null;

        try {
            validNumber.checkZero(0);
        } catch (ArithmeticException e) {
            exception = e;
        }

        assertNotNull(exception);
    }

    @Test
    public void addRealMethodTest() {

        when(validNumber.check(3)).thenCallRealMethod();
        assertEquals(true, validNumber.check(3));

        when(validNumber.check("a")).thenCallRealMethod();
        assertEquals(false, validNumber.check("a"));
    }

    @Test
    public void addDoubleToIntThenAnswerTest() {

        Answer<Integer> answer = new Answer<Integer>() {

            @Override
            public Integer answer(InvocationOnMock invocationOnMock) throws Throwable {
                return 7;
            }
        };

        when(validNumber.doubleToInt(7.777)).thenAnswer(answer);

        assertEquals(14, add.addInt(7.777));
    }

    @Test
    public void patterTest() {
        // Arrange
        when(validNumber.check(4)).thenReturn(true);
        when(validNumber.check(5)).thenReturn(true);

        // Act
        int result = add.add(4, 5);

        // Assert
        assertEquals(9, result);
    }

    @Test
    public void patterTest2() {

        // Given
        given(validNumber.check(4)).willReturn(true);
        given(validNumber.check(5)).willReturn(true);

        // When
        int result = add.add(4, 5);

        // Then
        assertEquals(9, result);
    }

    @Test
    public void argumentMatcherTest() {

        given(validNumber.check(Mockito.anyInt())).willReturn(true);
        given(validNumber.check(Mockito.anyInt())).willReturn(true);

        int result = add.add(4, 5);

        assertEquals(9, result);
    }

    @Test
    public void addPrintTest() {

        given(validNumber.check(4)).willReturn(true);
        given(validNumber.check(5)).willReturn(true);

        add.addPrint(4, 5);

        verify(validNumber, times(1)).check(4);
        verify(validNumber, times(1)).check(5);
    }
}
