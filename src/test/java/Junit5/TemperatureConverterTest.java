package Junit5;
import org.example.TemperatureConverter;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureConverterTest {
    @Test
    public void ConvertCelciusToFahrenheit(){
        TemperatureConverter converter = new TemperatureConverter();

        double result = converter.celsiusToFahrenheit(25);
        assertEquals(77, result);
    }

    @Test
    public void ConvertCelciusToFahrenheitNegative(){
        TemperatureConverter converter = new TemperatureConverter();

        double result = converter.celsiusToFahrenheit(-25);
        assertEquals(-13, result);
    }
}
