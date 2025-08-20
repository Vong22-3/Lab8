package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.CookingConversionCalculator;

// Vongpakorn Jaipanya 663380022-3

class BottomUpCookingTest {

	@ParameterizedTest
	@MethodSource("BUCookingTest")
	void TestBUCookingcase(double value,String choice,  String fromUnit, String toUnit, double ExpectResult) {
        CookingConversionCalculator Cooking = new CookingConversionCalculator();
        double actual = Cooking.convert(value, choice, fromUnit, toUnit);
        assertEquals(ExpectResult, actual, 0.01);
	}
	
	static Stream<Arguments> BUCookingTest() {
		return Stream.of(

				Arguments.arguments(10, "pressure", "pascal", "bar", 0),
				Arguments.arguments(77, "temperature", "fahrenheit", "celsius", 25),
				Arguments.arguments(30, "mass", "cup", "gram", 3750),
				Arguments.arguments(40, "liquid", "liter", "pint", 84.52)
				
				);
	}
}