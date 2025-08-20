package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.CookingConversionCalculator;

// Vongpakorn Jaipanya 663380022-3

class TopDownTest {

	@ParameterizedTest
	@MethodSource("TDTest")
	void TestTDcase(double value,String choice,  String fromUnit, String toUnit, double ExpectResult) {
		CookingConversionCalculator Cooking = new CookingConversionCalculator();
        double actual = Cooking.convert(value, choice, fromUnit, toUnit);
        assertEquals(ExpectResult, actual, 0.01);
	}
	
	static Stream<Arguments> TDTest() {
		return Stream.of(

				Arguments.arguments(10, "pressure", "pascal", "bar", 0),
				Arguments.arguments(20, "temperature", "fahrenheit", "celsius", 900.00),
				Arguments.arguments(30, "mass", "cup", "gram", 300.06),
				Arguments.arguments(40, "liquid", "liter", "pint", 600)
				
				);
	}

}