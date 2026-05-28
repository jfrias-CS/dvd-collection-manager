package dvdapp;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class DVDCollectionTester {

	private DVDCollection dvdlist = new DVDCollection();
	private static String filename1 = "dvddata.txt";
	private static String fileData1 = "ANGELS AND DEMONS,PG-13,138\nSTAR TREK,R,127\nUP,PG,95\n";
	private static String filename2 = "file1.txt";
	private static String fileData2 = "TEST1,G,1\nTEST2,PG,2\nTEST3,PG-13,3\nTEST4,R,4\n";
	// DVD 1 data
	private static final String TEST_TITLE_1 = "ALIEN";
	private static final String TEST_RATING_1 = "R";
	private static final String TEST_RATING_1_5 = "PG-13";
	private static final String TEST_RUNTIME_1 = "117";
	private static final String TEST_RUNTIME_1_5 = "1117";
	private static final int TEST_RUNTIME_1_INT = 117;
	private static final int TEST_RUNTIME_1_5_INT = 1117;
	// DVD 2 data
	private static final String TEST_TITLE_2 = "ANGELS AND DEMONS";
	private static final String TEST_RATING_2 = "PG-13";
	private static final String TEST_RUNTIME_2 = "138";
	private static final int TEST_RUNTIME_2_INT = 138;
	// DVD 3 data
	private static final String TEST_TITLE_3 = "BLADE RUNNER";
	private static final String TEST_RATING_3 = "R";
	private static final String TEST_RUNTIME_3 = "117";
	private static final int TEST_RUNTIME_3_INT = 117;
	// DVD 4 data
	private static final String TEST_TITLE_4 = "CAPTAIN AMERICA THE FIRST AVENGER";
	private static final String TEST_RATING_4 = "PG-13";
	private static final String TEST_RUNTIME_4 = "124";
	private static final int TEST_RUNTIME_4_INT = 124;
	// DVD 5 data
	private static final String TEST_TITLE_5 = "CASABLANCA";
	private static final String TEST_RATING_5 = "PG-13";
	private static final String TEST_RUNTIME_5 = "102";
	private static final int TEST_RUNTIME_5_INT = 102;
	// DVD 6 data
	private static final String TEST_TITLE_6 = "ETERNAL SUNSHINE OF THE SPOTLESS MIND";
	private static final String TEST_RATING_6 = "R";
	private static final String TEST_RUNTIME_6 = "108";
	private static final int TEST_RUNTIME_6_INT = 108;
	// DVD 7 data
	private static final String TEST_TITLE_7 = "FORREST GUMP";
	private static final String TEST_RATING_7 = "PG-13";
	private static final String TEST_RUNTIME_7 = "142";
	private static final int TEST_RUNTIME_7_INT = 142;
	// DVD 8 data
	private static final String TEST_TITLE_8 = "GOOD WILL HUNTING";
	private static final String TEST_RATING_8 = "R";
	private static final String TEST_RUNTIME_8 = "126";
	private static final int TEST_RUNTIME_8_INT = 126;
	// DVD 9 data: Empty title
	private static final String TEST_TITLE_9 = "";
	private static final String TEST_RATING_9 = "R";
	private static final String TEST_RUNTIME_9= "104";
	// DVD 10: Empty rating
	private static final String TEST_TITLE_10 = "Zodiac";
	private static final String TEST_RATING_10 = "";
	private static final String TEST_RUNTIME_10 = "157";
	// DVD 11: Invalid rating
	private static final String TEST_TITLE_11 = "Scream";
	private static final String TEST_RATING_11 = "p";
	private static final String TEST_RUNTIME_11 = "111";
	// DVD 12: Invalid runtime
	private static final String TEST_TITLE_12 = "UP";
	private static final String TEST_RATING_12 = "PG";
	private static final String TEST_RUNTIME_12 = "-95";
	// Invalid ratings
	private static final String TEST_INVALID_TITLE = "";
	private static final String TEST_INVALID_BLANK_RATING = "";
	private static final String TEST_INVALID_RATING = "p";
	private static final String TEST_INVALID_BLANK_RUNTIME = "";
	private static final String TEST_INVALID_NEGATIVE_RUNTIME = "-1";
	// PG-13: 4
	// R: 4
	@Test
	void testToString() {
		int runtimeCount = 0;
		String dvds = "";
		// Test dvdlist is initialized but to 0 dvds
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtimeCount = 0 | getTotalRunningTime = 0
		// Add DVD 1
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		runtimeCount += TEST_RUNTIME_1_INT; // runtimeCount = 117
		dvds += TEST_TITLE_1 + "," + TEST_RATING_1 + "," + TEST_RUNTIME_1 + "\n";
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtime = 117 | getTotalRunningTime = 117
		assertEquals(dvds, dvdlist.toString(), "toString method should return: " + dvds);
		// Add DVD 2
		dvdlist.addOrModifyDVD(TEST_TITLE_2, TEST_RATING_2, TEST_RUNTIME_2); // runtime = 138
		runtimeCount += TEST_RUNTIME_2_INT; 
		dvds += TEST_TITLE_2 + "," + TEST_RATING_2 + "," + TEST_RUNTIME_2 + "\n";
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		assertEquals(dvds, dvdlist.toString(), "toString method should return: " + dvds);
		// Add DVD 3
		dvdlist.addOrModifyDVD(TEST_TITLE_3, TEST_RATING_3, TEST_RUNTIME_3);
		runtimeCount += TEST_RUNTIME_3_INT;
		dvds += TEST_TITLE_3 + "," + TEST_RATING_3 + "," + TEST_RUNTIME_3 + "\n";
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		assertEquals(dvds, dvdlist.toString(), "toString method should return: " + dvds);
		// Add DVD 4
		dvdlist.addOrModifyDVD(TEST_TITLE_4, TEST_RATING_4, TEST_RUNTIME_4);
		runtimeCount += TEST_RUNTIME_4_INT;
		dvds += TEST_TITLE_4 + "," + TEST_RATING_4 + "," + TEST_RUNTIME_4 + "\n";
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		assertEquals(dvds, dvdlist.toString(), "toString method should return: " + dvds);
		// Add DVD 5
		dvdlist.addOrModifyDVD(TEST_TITLE_5, TEST_RATING_5, TEST_RUNTIME_5);
		runtimeCount += TEST_RUNTIME_5_INT;
		dvds += TEST_TITLE_5 + "," + TEST_RATING_5 + "," + TEST_RUNTIME_5 + "\n";
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		assertEquals(dvds, dvdlist.toString(), "toString method should return: " + dvds);
		
	}
	@Test
	void testAddMethod() {
		int runtimeCount = 0;
		int totalPG_13 = 4;
		int numOfPG_13 = 0;
		int total_R = 4;
		int numOfR = 0;
		// Test dvdlist is initialized but to 0 dvds
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtimeCount = 0 | getTotalRunningTime = 0
		// Add DVD 1
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		runtimeCount += TEST_RUNTIME_1_INT; // runtimeCount = 117
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtime = 117 | getTotalRunningTime = 117
		// Add DVD 2
		dvdlist.addOrModifyDVD(TEST_TITLE_2, TEST_RATING_2, TEST_RUNTIME_2); // runtime = 138
		runtimeCount += TEST_RUNTIME_2_INT; 
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		// Add DVD 3
		dvdlist.addOrModifyDVD(TEST_TITLE_3, TEST_RATING_3, TEST_RUNTIME_3);
		runtimeCount += TEST_RUNTIME_3_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add DVD 4
		dvdlist.addOrModifyDVD(TEST_TITLE_4, TEST_RATING_4, TEST_RUNTIME_4);
		runtimeCount += TEST_RUNTIME_4_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add DVD 5
		dvdlist.addOrModifyDVD(TEST_TITLE_5, TEST_RATING_5, TEST_RUNTIME_5);
		runtimeCount += TEST_RUNTIME_5_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add DVD 6
		dvdlist.addOrModifyDVD(TEST_TITLE_6, TEST_RATING_6, TEST_RUNTIME_6);
		runtimeCount += TEST_RUNTIME_6_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		//Add DVD 7
		dvdlist.addOrModifyDVD(TEST_TITLE_7, TEST_RATING_7, TEST_RUNTIME_7);
		runtimeCount += TEST_RUNTIME_7_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add DVD 8
		dvdlist.addOrModifyDVD(TEST_TITLE_8, TEST_RATING_8, TEST_RUNTIME_8);
		runtimeCount += TEST_RUNTIME_8_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add invalid movies
		dvdlist.addOrModifyDVD(TEST_TITLE_9, TEST_RATING_9, TEST_RUNTIME_9);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add invalid movies
		dvdlist.addOrModifyDVD(TEST_TITLE_10, TEST_RATING_10, TEST_RUNTIME_10);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add invalid movies
		dvdlist.addOrModifyDVD(TEST_TITLE_11, TEST_RATING_11, TEST_RUNTIME_11);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add invalid movies
		dvdlist.addOrModifyDVD(TEST_TITLE_12, TEST_RATING_12, TEST_RUNTIME_12);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add invalid movies
		// Get number of rated PG-13 and R movies
		numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		numOfR = dvdlist.getDVDsByRating(TEST_RATING_2).split("\n").length;
		
		assertEquals(totalPG_13, numOfPG_13, "The total amount of PG-13 films should be " + totalPG_13);
		assertEquals(total_R, numOfR, "The total amount of R films should be " + total_R);
	}
	
	@Test
	void testAddInvalidDVD() {
		int runtimeCount = 0;
		// Test invalid title is not acceptable
		dvdlist.addOrModifyDVD(TEST_TITLE_9, TEST_RATING_9, TEST_RUNTIME_9);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Test invalid rating is not acceptable
		dvdlist.addOrModifyDVD(TEST_TITLE_10, TEST_RATING_10, TEST_RUNTIME_10);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		dvdlist.addOrModifyDVD(TEST_TITLE_11, TEST_RATING_11, TEST_RUNTIME_11);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Test invalid runtime is not acceptable 
		dvdlist.addOrModifyDVD(TEST_TITLE_12, TEST_RATING_12, TEST_RUNTIME_12);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
	}
	@Test
	void testModifyMethod() {
		int runtimeCount = 0;
		int totalPG_13 = 0;
		int numOfPG_13 = 0;
		int total_R = 0;
		int numOfR = 0;
		int invalidRatings = 0;
		
		// Add valid dvd first
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		runtimeCount += TEST_RUNTIME_1_INT; // 117
		total_R++;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		
		
		String ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		assertEquals(total_R, numOfR, "Number of rated R films should be: " + total_R); // 1 rated R film should be present
		
		// Test changing rating to valid entry
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1_5, TEST_RUNTIME_1); // should change rating R -> PG-13
		total_R--;
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1_5);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_1_5).split("\n").length;
		}
		totalPG_13++;
		assertEquals(total_R, numOfR, "Number of rated R films should be: " + total_R);
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 films should be: " + totalPG_13);
		
		
		// Test changing rating to blank entry
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_INVALID_BLANK_RATING, TEST_RUNTIME_1); // Try changing to blank rating
		
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1_5);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_1_5).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_INVALID_BLANK_RATING);
		if (ratedDVDs.isEmpty()) {
			invalidRatings = 0;
		} else {
			invalidRatings++;
		}
		
		assertEquals(total_R, numOfR, "Number of rated R films should be: " + total_R); // should be 0 R movies
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 films should be: " + totalPG_13); // should be 1 PG-13 movies
		assertEquals(0, invalidRatings, "Number of invalid ratings should be: 0");
		
		// Test changing rating to invalid entry
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_INVALID_RATING, TEST_RUNTIME_1); // Try changing to invalid rating
		
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1_5);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_1_5).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_INVALID_BLANK_RATING);
		if (ratedDVDs.isEmpty()) {
			invalidRatings = 0;
		} else {
			invalidRatings++;
		}
		
		assertEquals(total_R, numOfR, "Number of rated R films should be: " + total_R); // should be 0
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 films should be: " + totalPG_13); // should be 1
		assertEquals(0, invalidRatings, "Number of invalid ratings should be: 0"); // should be 0
		
		// Change running time to valid entry
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1_5, TEST_RUNTIME_1_5); // should change runtime
		runtimeCount -= TEST_RUNTIME_1_INT; // 117 -= 117 => 0
		runtimeCount += TEST_RUNTIME_1_5_INT; // 0 += 1117 
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Test changing runtime to blank entry
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1_5, TEST_INVALID_BLANK_RUNTIME); // runtime does not change
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Test changing runtime to invalid entry
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1_5, TEST_INVALID_NEGATIVE_RUNTIME);
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
	}
	
	@Test
	void testRemoveDVD() {
		int runtimeCount = 0;
		// Test dvdlist is initialized but to 0 dvds
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtimeCount = 0 | getTotalRunningTime = 0
		// Add DVD 1
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		runtimeCount += TEST_RUNTIME_1_INT; // runtimeCount = 117
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtime = 117 | getTotalRunningTime = 117
		// Add DVD 2
		dvdlist.addOrModifyDVD(TEST_TITLE_2, TEST_RATING_2, TEST_RUNTIME_2); // runtime = 138
		runtimeCount += TEST_RUNTIME_2_INT; 
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		// Add DVD 3
		dvdlist.addOrModifyDVD(TEST_TITLE_3, TEST_RATING_3, TEST_RUNTIME_3);
		runtimeCount += TEST_RUNTIME_3_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		
		// Remove first dvd from list 
		dvdlist.removeDVD(TEST_TITLE_1);
		runtimeCount -= TEST_RUNTIME_1_INT; // remove running time from list
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // verify it was removed
		dvdlist.removeDVD(TEST_INVALID_TITLE); // attempt to remove invalid movie from list
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // verify no action was taken
		
	}
	
	@Test
	void testGetDVDSByRating() {
		int runtimeCount = 0;
		int totalPG_13 = 0;
		int numOfPG_13 = 0;
		int total_R = 0;
		int numOfR = 0;
		int invalidRatings = 0;
		// Test dvdlist is initialized but to 0 dvds
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtimeCount = 0 | getTotalRunningTime = 0
		// Add DVD 1
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		runtimeCount += TEST_RUNTIME_1_INT; // runtimeCount = 117
		total_R++;
		String ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtime = 117 | getTotalRunningTime = 117
		assertEquals(total_R, numOfR, "Number of rated R movies should be: " + total_R); // 1 rated R movie
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 movies should be: " + totalPG_13); // 0 rated PG-13 movies
		
		// Add DVD 2
		dvdlist.addOrModifyDVD(TEST_TITLE_2, TEST_RATING_2, TEST_RUNTIME_2); // runtime = 138
		runtimeCount += TEST_RUNTIME_2_INT; 
		totalPG_13++;
		
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_2);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_2).split("\n").length;
		}
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		assertEquals(total_R, numOfR, "Number of rated R movies should be: " + total_R); // 1 rated R movie
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 movies should be: " + totalPG_13); // 1 rated PG-13 movie
		
		// Add DVD 3
		dvdlist.addOrModifyDVD(TEST_TITLE_3, TEST_RATING_3, TEST_RUNTIME_3);
		runtimeCount += TEST_RUNTIME_3_INT;
		total_R++;
		
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_2);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_2).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_3);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_3).split("\n").length;
		}
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		assertEquals(total_R, numOfR, "Number of rated R movies should be: " + total_R); // 2 rated R movie
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 movies should be: " + totalPG_13); // 1 rated PG-13 movie
		
		
		// Add DVD 4
		dvdlist.addOrModifyDVD(TEST_TITLE_4, TEST_RATING_4, TEST_RUNTIME_4);
		runtimeCount += TEST_RUNTIME_4_INT;
		totalPG_13++;
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_2);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_2).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_3);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_3).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_4);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_4).split("\n").length;
		}
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		assertEquals(total_R, numOfR, "Number of rated R movies should be: " + total_R); // 2 rated R movie
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 movies should be: " + totalPG_13); // 2 rated PG-13 movie
		
		
		// Test invalid ratings
		ratedDVDs = dvdlist.getDVDsByRating(TEST_INVALID_RATING);
		if (ratedDVDs.isEmpty()) {
			invalidRatings = 0;
		} else {
			invalidRatings = dvdlist.getDVDsByRating(TEST_INVALID_RATING).split("\n").length;
		}
		assertEquals(0, invalidRatings, "Number of invalidRatings movies should be: " + total_R); 
		
		ratedDVDs = dvdlist.getDVDsByRating(TEST_INVALID_BLANK_RATING);
		if (ratedDVDs.isEmpty()) {
			invalidRatings = 0;
		} else {
			invalidRatings = dvdlist.getDVDsByRating(TEST_INVALID_BLANK_RATING).split("\n").length;
		}
		assertEquals(0, invalidRatings, "Number of invalidRatings movies should be: " + total_R); 
		
		// Remove 1 of each
		dvdlist.removeDVD(TEST_TITLE_1);
		runtimeCount -= TEST_RUNTIME_1_INT;
		total_R--;
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_2);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_2).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_3);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_3).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_4);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_4).split("\n").length;
		}
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		assertEquals(total_R, numOfR, "Number of rated R movies should be: " + total_R); // 2 rated R movie
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 movies should be: " + totalPG_13); // 2 rated PG-13 movie
		
		dvdlist.removeDVD(TEST_TITLE_2);
		runtimeCount -= TEST_RUNTIME_2_INT;
		totalPG_13--;
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_1);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_1).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_2);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_2).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_3);
		if (ratedDVDs.isEmpty()) {
			numOfR = 0;
		} else {
			numOfR = dvdlist.getDVDsByRating(TEST_RATING_3).split("\n").length;
		}
		ratedDVDs = dvdlist.getDVDsByRating(TEST_RATING_4);
		if (ratedDVDs.isEmpty()) {
			numOfPG_13 = 0;
		} else {
			numOfPG_13 = dvdlist.getDVDsByRating(TEST_RATING_4).split("\n").length;
		}
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		assertEquals(total_R, numOfR, "Number of rated R movies should be: " + total_R); // 2 rated R movie
		assertEquals(totalPG_13, numOfPG_13, "Number of rated PG-13 movies should be: " + totalPG_13); // 2 rated PG-13 movie
		
	}
	
	@Test 
	void testGetTotalRunningTime() {
		int runtimeCount = 0;
		// Test dvdlist is initialized but to 0 dvds
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtimeCount = 0 | getTotalRunningTime = 0
		// Add DVD 1
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		runtimeCount += TEST_RUNTIME_1_INT; // runtimeCount = 117
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); // runtime = 117 | getTotalRunningTime = 117
		// Add DVD 2
		dvdlist.addOrModifyDVD(TEST_TITLE_2, TEST_RATING_2, TEST_RUNTIME_2); // runtime = 138
		runtimeCount += TEST_RUNTIME_2_INT; 
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount); 
		// Add DVD 3
		dvdlist.addOrModifyDVD(TEST_TITLE_3, TEST_RATING_3, TEST_RUNTIME_3);
		runtimeCount += TEST_RUNTIME_3_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add DVD 4
		dvdlist.addOrModifyDVD(TEST_TITLE_4, TEST_RATING_4, TEST_RUNTIME_4);
		runtimeCount += TEST_RUNTIME_4_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// Add DVD 5
		dvdlist.addOrModifyDVD(TEST_TITLE_5, TEST_RATING_5, TEST_RUNTIME_5);
		runtimeCount += TEST_RUNTIME_5_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		
		// Remove 1 dvd
		dvdlist.removeDVD(TEST_TITLE_1);
		runtimeCount -= TEST_RUNTIME_1_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		// remove another dvd
		dvdlist.removeDVD(TEST_TITLE_2);
		runtimeCount -= TEST_RUNTIME_2_INT;
		assertEquals(runtimeCount, dvdlist.getTotalRunningTime(), "Runtime should be " + runtimeCount);
		
	}
	
	@Test
	void testLoadData() {
		dvdlist.loadData(filename1);
		assertEquals(fileData1, dvdlist.toString(), "Loaded data should be: " + fileData1);
	}
	
	
	@Test
	void testSave() {
		dvdlist.loadData(filename2);
		dvdlist.addOrModifyDVD(TEST_TITLE_1, TEST_RATING_1, TEST_RUNTIME_1);
		dvdlist.save();
		dvdlist.loadData(filename2);
		String newFileData = TEST_TITLE_1 + "," + TEST_RATING_1 + "," + TEST_RUNTIME_1 + "\n" + fileData2;
		assertEquals(newFileData, dvdlist.toString(), "Saved data should be: " + newFileData);
	}

}
