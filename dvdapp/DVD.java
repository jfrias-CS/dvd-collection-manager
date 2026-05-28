package dvdapp;
public class DVD {

	// Fields:

	private String title;		// Title of this DVD
	private String rating;		// Rating of this DVD
	private int runningTime;	// Running time of this DVD in minutes

	// Class constructor
	public DVD(String dvdTitle, String dvdRating, int dvdRunningTime) {
		setTitle(dvdTitle);
		setRating(dvdRating);
		setRunningTime(dvdRunningTime);
	}
	// Getters
	public String getTitle() {	
		return this.title;
	}
	
	public String getRating() {
		return this.rating;
	}
	
	public int getRunningTime() 
	{
		return this.runningTime;	
	}

	// Setters
	public void setTitle(String newTitle) {
		if (newTitle == null || newTitle.isBlank()) {
			throw new IllegalArgumentException("Movie title cannot be blank.");
		}
		this.title = newTitle;
	}

	public void setRating(String newRating) {
		if (newRating == null || newRating.isBlank() || (!"G".equals(newRating) && !"PG".equals(newRating) && !"PG-13".equals(newRating) && !"R".equals(newRating))) {
			throw new IllegalArgumentException("Rating must be: G, PG, PG-13, or R.");
		}
		this.rating = newRating;
	}

	public void setRunningTime(int newRunningTime) {
		if (newRunningTime < 0) {
			throw new IllegalArgumentException("Runningtime must be positive.");
		}
		this.runningTime = newRunningTime;
	}

	@Override
	// return DVD object as string
	public String toString() {
		return this.getTitle() + "," + this.getRating() + "," + String.valueOf(this.getRunningTime());
	}
}
