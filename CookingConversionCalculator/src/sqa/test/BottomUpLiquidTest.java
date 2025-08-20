package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import sqa.main.LiquidVolumeConverter;

// Vongpakorn Jaipanya 663380022-3

class BottomUpLiquidTest {

	@ParameterizedTest
	@MethodSource("BULiquidTest")
	void TestBULiquidcase(double value, String fromUnit, String toUnit, double ExpectResult) {
		LiquidVolumeConverter Liquid = new LiquidVolumeConverter();
        double actual = Liquid.convert(value, fromUnit, toUnit);
        assertEquals(ExpectResult, actual, 0.01);
	}
	
	static Stream<Arguments> BULiquidTest() {
		return Stream.of(

				Arguments.arguments(0, "cup", "ml", 0),
				Arguments.arguments(100, "cup", "oz", 800),
				Arguments.arguments(200, "teaspoon", "ml", 1000),
				Arguments.arguments(5, "pint", "ml", 2365.88),
				Arguments.arguments(50, "liter", "gallon", 13.2)
				
				);
	}
	
}