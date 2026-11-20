package com.shayancse.TestingApp.module7TestingApplication;

import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@Slf4j
class Module7TestingApplicationTests {

	@BeforeEach
	void setUp() {
		log.info("Starting the method, setting up config");
	}

	@AfterEach
	void tearDown() {
		log.info("Stopping the method");
	}

	@BeforeAll
	static void setUpOnce() {
		log.info("Setting up config..");

	}

	@AfterAll
	static void tearDownOnce() {
		log.info("Tearing down All...");

	}

	@Test
	//@Disabled
	void testNumberOne() {
		int a = 5;
		int b = 3;

		int result = addTwoNumbers(a, b);

		//Assertions.assertEquals(8, result); //This one is coming from Jupiter


//		assertThat(result).isEqualTo(8)
//				.isCloseTo(9, Offset.offset(1));
//		; //This Assertions is coming from assertj

		assertThat("Apple")
				.isEqualTo("Apple")
				.hasSize(5)
				.startsWith("App")
				.endsWith("le");
	}

	@Test
	//@DisplayName("displayTestNameTwo")
	void testDivideTwoNumbers_whenDenominatorIsZero_thenArithmeticException() {
		int a = 5;
		int b = 0;

		Assertions.assertThatThrownBy(() -> divideTwoNumbers(a, b))
				.isInstanceOf(ArithmeticException.class)
				.hasMessage("Tried to divide by zero");

	}

	int addTwoNumbers(int a, int b) {
		return a + b;
	}

	double divideTwoNumbers(int a, int b) {
		try {
			return a / b;
		} catch (ArithmeticException e) {
			log.error( " Arithmetic exception occurs: "+ e.getMessage());
			throw new ArithmeticException("Tried to divide by zero");
		}
	}

}
