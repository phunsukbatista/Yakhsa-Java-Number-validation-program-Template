package com.yaksha.assignment;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberValidationProgram {

	public static void main(String[] args) {
		// Sample test cases
		String number = "12345";
		String decimal = "123.45";
		String negativeNumber = "-12345";
		String invalidDecimal = "123.45.67";

		// Validate if the input string is a valid integer
		if (isValidInteger(number)) {
			System.out.println(number + " is a valid integer.");
		} else {
			System.out.println(number + " is NOT a valid integer.");
		}

		// Validate if the input string is a valid decimal number
		if (isValidDecimal(decimal)) {
			System.out.println(decimal + " is a valid decimal number.");
		} else {
			System.out.println(decimal + " is NOT a valid decimal number.");
		}

		// Validate a negative integer
		if (isValidInteger(negativeNumber)) {
			System.out.println(negativeNumber + " is a valid integer.");
		} else {
			System.out.println(negativeNumber + " is NOT a valid integer.");
		}

		// Validate an invalid decimal
		if (isValidDecimal(invalidDecimal)) {
			System.out.println(invalidDecimal + " is a valid decimal number.");
		} else {
			System.out.println(invalidDecimal + " is NOT a valid decimal number.");
		}
	}

	// Method to check if a string represents a valid integer
	public static boolean isValidInteger(String input) {
		String integerRegex = "^-?\\d+$";
		Pattern pattern = Pattern.compile(integerRegex);
		Matcher matcher = pattern.matcher(input);
		return matcher.matches();
	}

	// Method to check if a string represents a valid decimal number
	public static boolean isValidDecimal(String input) {
		String decimalRegex = "^-?\\d*\\.\\d+$";
		Pattern pattern = Pattern.compile(decimalRegex);
		Matcher matcher = pattern.matcher(input);
		return matcher.matches();
	}
}
