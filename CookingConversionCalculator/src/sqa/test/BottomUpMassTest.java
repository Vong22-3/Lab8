package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.MassConverter;

// Vongpakorn Jaipanya 663380022-3

class BottomUpMassTest {

	@ParameterizedTest
	@MethodSource("BUMassTest")
	void TestBUMasscase(double value,  String fromUnit, String toUnit, double ExpectResult) {
		MassConverter Mass = new MassConverter();
        double actual = Mass.convert(value, fromUnit, toUnit);
        assertEquals(ExpectResult, actual, 0.01);
	}
	
	static Stream<Arguments> BUMassTest() {
		return Stream.of(

				Arguments.arguments(2, "cup", "gram", 250),
				Arguments.arguments(2, "pound", "kilogram", 0.908),
				Arguments.arguments(100, "teaspoon", "gram", 300),
				Arguments.arguments(5, "gram", "oz", 0.175),
				Arguments.arguments(10, "gram", "pound", 22.05)
				);
	}

}