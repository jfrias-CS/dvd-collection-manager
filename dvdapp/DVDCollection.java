package dvdapp;
import java.io.*;
import java.util.Scanner;

public class DVDCollection {

	// Data fields
	
	/** The current number of DVDs in the array */
	private int numdvds;
	
	/** The array to contain the DVDs */
	private DVD[] dvdArray;
	
	/** The name of the data file that contains DVD data */
	private String sourceName;

	
	/** Boolean flag to indicate whether the DVD collection was
	    modified since it was last saved. */
	private boolean modified;
	/**
	 *  Constructs an empty directory as an array
	 *  with an initial capacity of 7. When we try to
	 *  insert into a full array, we will double the size of
	 *  the array first.
	 */
	public DVDCollection() {
		numdvds = 0;
		dvdArray = new DVD[7];
		modified = false;
	}
	
	public String toString() {
		// Return a string containing all the DVDs in the
		// order they are stored in the array along with
		// the values for numdvds and the length of the array.
		// See homework instructions for proper format.
		// Should not print anything	
		String dvdToString = "";
		
		for (int i = 0; i < this.numdvds; ++i) {
			dvdToString += this.dvdArray[i].toString() + "\n";
		}
		return dvdToString;
	}

	public void addOrModifyDVD(String title, String rating, String runningTime) {
		// NOTE: Be careful. Running time is a string here
		// since the user might enter non-digits when prompted.
		// If the array is full and a new DVD needs to be added,
		// double the size of the array first.
		
		// Test DVD collection is initiated
		if (this.dvdArray == null) { 
			return;
		}
		if (title == null || title.isBlank() || rating == null || rating.isBlank() || runningTime == null || runningTime.isBlank()) {
			return;
		}
		
		
		String validTitle = title.toUpperCase().trim();
		String validRating = rating.toUpperCase().trim();
		int validRuntime;
		if (!"G".equals(validRating) && !"PG".equals(validRating) && !"PG-13".equals(validRating) && !"R".equals(validRating)) {
			return;
		}
		try {
			validRuntime = Integer.parseInt(runningTime.trim());
			if (validRuntime <= 0) {
				return;
			}
		} catch (NumberFormatException e) {
			return;
		}
		// Check if DVD is in collection and modify if so
		for (int i = 0; i < this.numdvds; ++i) {
			if (this.dvdArray[i].getTitle().toUpperCase().trim().equals(validTitle)) {
				this.dvdArray[i].setRating(validRating);
				this.dvdArray[i].setRunningTime(validRuntime);
				modified = true;
				return; // exit out of add function after modification has been complete
			}
		}
		// Check if we need to resize the array
		if (this.numdvds == this.dvdArray.length) {
			upsizeCollection();
		}
		int insert = 0;
		while (insert < this.numdvds && dvdArray[insert].getTitle().compareTo(validTitle) < 0) {
			insert++;
		}
		for (int i = numdvds; i > insert; --i) {
			this.dvdArray[i] = dvdArray[i - 1];
		}
		// Add New Title to Collection;
		this.dvdArray[insert] = new DVD(validTitle, validRating, validRuntime);
		numdvds++;
		modified = true;
		
	}
	
	// Function used to increase array size by 2 if attempting to add once capacity is reached
	// we also do a hard copy
	private void upsizeCollection() {
		int newSize = 2 * this.dvdArray.length;
		DVD[] newDVDArray = new DVD[newSize];
		// Run deep copy
		for (int i = 0; i < this.numdvds; ++i) {
			newDVDArray[i] = this.dvdArray[i];
		}
		this.dvdArray = newDVDArray;
	}
	
	// If collection is decreased to a size smaller than half of the current capacity - 1, 
	// we shrink size of array to half and do hard copy
	private void downsizeCollection() {
		int newSize = this.dvdArray.length / 2;
		if (newSize >= 7) {			
			DVD[] newDVDArray = new DVD[newSize];
			for (int i = 0; i < this.numdvds; ++i) {
				newDVDArray[i] = this.dvdArray[i];
			}
		this.dvdArray = newDVDArray;
		}
	}
	
	// Remove a DVD from collection if it exits
	public void removeDVD(String title) {
		// Validate input
		if (title == null || title.isBlank()) {
			return;
		}
		String validTitle = title.toUpperCase().trim();
		// Search for desired DVD in collection
		int indexToRemove = -1;
		for (int i = 0; i < this.numdvds; ++i) {
			if (this.dvdArray[i].getTitle().equals(validTitle)) {
				indexToRemove = i;
				break;
			}
		}
		
		// If DVD is not in collection
		if (indexToRemove == -1) {
			return;
		}
		
		// If DVD is found in collection
		for (int j = indexToRemove; j < this.numdvds - 1; ++j) {
			this.dvdArray[j] = this.dvdArray[j + 1];
		}
		
		this.dvdArray[this.numdvds - 1] = null;
		this.numdvds--;
		this.modified = true;
		if (this.numdvds < this.dvdArray.length / 2 && this.dvdArray.length > 7) {			
			downsizeCollection();
		}
	}
	
	// Return DVD titles with requested rating if it is valid
	public String getDVDsByRating(String rating) {
		if (rating == null || rating.isBlank()) {
			return "";
		}
		String validRating = rating.toUpperCase().trim();
		if (!"G".equals(validRating) && !"PG".equals(validRating) && !"PG-13".equals(validRating) && !"R".equals(validRating)) {
			return "";
		}
		String matches = "";
		for (int i = 0; i < this.numdvds; i++) {
			if (validRating.equals(this.dvdArray[i].getRating().toUpperCase().trim())) {
				matches += this.dvdArray[i].toString() + "\n";
			}
		}
		
		return matches;
	}

	// Calculate total running time of DVD collection
	public int getTotalRunningTime() {
		int totalRunTime = 0;
		for (int i = 0; i < this.numdvds; ++i) {
			totalRunTime += this.dvdArray[i].getRunningTime();
		}
		return totalRunTime;
	}

	// Loads data from chosen file if it exists
	// Otherwise create new file and use that as final save place
	public void loadData(String filename) {
		this.sourceName = filename;
        File file = new File(filename);
        
        if (!file.exists()) {
            numdvds = 0;
            return; // Start with empty collection
        }
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    // Stop at point of corruption
                    return; 
                }
                String title = parts[0];
                String rating = parts[1];
                String runtime = parts[2];
                // Use addOrModifyDVD to insert the data. It handles sorting and validation.
                this.addOrModifyDVD(title, rating, runtime);
                this.modified = true;
            }
        } catch (FileNotFoundException e) {
            numdvds = 0;
        }
    }
	
	// Overwrites data in loaded file to current DVD collection
	public void save() {
		if (this.sourceName == null || this.sourceName.isBlank()) {
			return;
		}
		try (FileWriter writer = new FileWriter(this.sourceName)) {
			writer.write(this.toString());
			this.modified = false;
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}	
}
