package com.epam.engx.cleancode.naming.task3;

public class HarshadNumberPrinter {

	// print some Harshad numbers
	public String printHarshadNumbers() {
		StringBuilder result = new StringBuilder();
		long limit  = 200; // limit the seq of Harshad numbers
		for (int number = 1; number <= limit ; number++) {
			if (number % calculateDigitSum(number) == 0) {
				result.append(number).append("\n");
			}
		}
		return result.toString();
	}

	private int calculateDigitSum(int number) {
		int digitSum = 0;
		while (number != 0) {
            digitSum += number % 10;
			number = number / 10;
        }
		return digitSum;
	}

}
