package testutils;

import com.yaksha.assignment.NumberValidationProgram;

public class AutoGrader {

	// Test if the code correctly implements the number validation using regular
	// expressions
	public boolean testNumberValidation() {
		System.out.println("Starting testNumberValidation...");

		// Sample test cases
		String integerTestValue = "12345";
		String decimalTestValue = "123.45";
		String invalidIntegerTestValue = "abc123";
		String invalidDecimalTestValue = "123.45.67";

		// Validate integer and decimal validation methods directly
		boolean integerTestPassed = NumberValidationProgram.isValidInteger(integerTestValue)
				&& !NumberValidationProgram.isValidInteger(invalidIntegerTestValue);
		boolean decimalTestPassed = NumberValidationProgram.isValidDecimal(decimalTestValue)
				&& !NumberValidationProgram.isValidDecimal(invalidDecimalTestValue);

		// Log the results of the tests
		System.out.println("Integer validation test passed: " + integerTestPassed);
		System.out.println("Decimal validation test passed: " + decimalTestPassed);

		// Final result - all the checks should pass
		boolean result = integerTestPassed && decimalTestPassed;

		System.out.println("Test result: " + result);
		return result;
	}
}
