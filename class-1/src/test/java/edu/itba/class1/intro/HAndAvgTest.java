package edu.itba.class1.intro;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class HAndAvgTest {

	@ParameterizedTest
	@NullAndEmptySource
	void testAverageAndHighestGradeWithWhenNullOrEmpty(final int[] input) {
		// Given
		final var handAvg = new HAndAvg();

		// When
		final var result = handAvg.averageAndHighestGrade(input);

		// Then
		assertThat(result, is("A&H:0.0,0.0"));
	}

	@Test
	void testAverageAndHighestGradeWithPositiveNumbers() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {1, 2, 3, 4, 5};

		// When
		final var result = handAvg.averageAndHighestGrade(input);

		// Then
		assertThat(result, is("A&H:3.0,5.0"));
	}

	@Test
	void testAverageAndHighestGradeWithNegativeNumbers() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {-1, -2, -3, -4, -5};

		// When
		final var result = handAvg.averageAndHighestGrade(input);

		// Then
		assertThat(result, is("A&H:-3.0,-1.0"));
	}

	@Test
	void testAverageAndHighestGradeWithMixedNumbers() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {-1, 2, -3, 4, -5};

		// When
		final var result = handAvg.averageAndHighestGrade(input);

		// Then
		assertThat(result, is("A&H:-0.6,4.0"));
	}

	@Test
	void testAverageAndHighestGradeWithSingleNumber() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {42};

		// When
		final var result = handAvg.averageAndHighestGrade(input);

		// Then
		assertThat(result, is("A&H:42.0,42.0"));
	}
}
