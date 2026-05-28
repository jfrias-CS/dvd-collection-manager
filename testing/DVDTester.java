package testing;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import dvdapp.DVD;



public class DVDTester {
	// All valid entries
	private static final String TEST_TITLE_1 = "Inception";
	private static final String TEST_RATING_1 = "PG-13";
	private static final int TEST_RUNTIME_1 = 148;
	private static final String TEST_TO_STRING_1 = "Inception,PG-13,148";
	// Missing title
	private static final String TEST_TITLE_2 = "";
	private static final String TEST_RATING_2 = "R";
	private static final int TEST_RUNTIME_2 = 104;
	// Missing rating
	private static final String TEST_TITLE_3 = "Zodiac";
	private static final String TEST_RATING_3 = "";
	private static final int TEST_RUNTIME_3 = 157;
	// Invalid rating
	private static final String TEST_TITLE_4 = "Scream";
	private static final String TEST_RATING_4 = "p";
	private static final int TEST_RUNTIME_4 = 111;
	// Invalid runtime
	private static final String TEST_TITLE_5 = "UP";
	private static final String TEST_RATING_5 = "PG";
	private static final int TEST_RUNTIME_5 = -95;
	
	@Test
	public void testCreateDVDSuccess() {
		// Test to make sure dvd1 has correct data
		DVD dvd1 = new DVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);		
		assertEquals(TEST_TITLE_1, dvd1.getTitle(), "The title should match the constructor input.");
		assertEquals(TEST_RATING_1, dvd1.getRating(), "The age rating should match the constructor input.");
		assertEquals(TEST_RUNTIME_1, dvd1.getRunningTime(), "The run time should match the constructor input.");
		assertEquals(TEST_TO_STRING_1, dvd1.toString(), "The toString method should be: " + TEST_TO_STRING_1);
	}
	
	@Test
	public void constructor_ShouldThrowException_WhenTitleIsBlank() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new DVD(TEST_TITLE_2, TEST_RATING_2, TEST_RUNTIME_2);
	    });
	}

	@Test
	public void constructor_ShouldThrowException_WhenRatingIsBlank() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new DVD(TEST_TITLE_3, TEST_RATING_3, TEST_RUNTIME_3);
	    });
	}

	@Test
	public void constructor_ShouldThrowException_WhenRatingIsInvalid() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new DVD(TEST_TITLE_4, TEST_RATING_4, TEST_RUNTIME_4);
	    });
	}

	@Test
	public void constructor_ShouldThrowException_WhenRuntimeIsNegative() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new DVD(TEST_TITLE_5, TEST_RATING_5, TEST_RUNTIME_5);
	    });
	}
}
