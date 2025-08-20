package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.TemperatureConverter;

// Vongpakorn Jaipanya 663380022-3

class BottomUpTempTest {

	@ParameterizedTest
	@MethodSource("BUTempTest")
	void TestBUTempcase(double value,  String fromUnit, String toUnit, double ExpectResult) {
		TemperatureConverter Temp = new TemperatureConverter();
        double actual = Temp.convert(value, fromUnit, toUnit);
        assertEquals(ExpectResult, actual, 0.01);
	}
	
	static Stream<Arguments> BUTempTest() {
		return Stream.of(

				Arguments.arguments(41, "fahrenheit", "celsius", 5),
				Arguments.arguments(122, "fahrenheit", "celsius", 50),
				Arguments.arguments(-32, "fahrenheit", "celsius", 0),
				Arguments.arguments(100, "celsius", "fahrenheit", 212),
				Arguments.arguments(0, "celsius", "fahrenheit", 32)
				);
	}

}