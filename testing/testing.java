package testing;
import dvdapp.DVDCollection;

public class testing {
	public static void main(String[] args) {
		DVDCollection dvdlist = new DVDCollection();
		dvdlist.addOrModifyDVD("Avengers", "PG-13", "230");
		int length = dvdlist.getDVDsByRating("R").split("\n").length;
		System.out.println("Moives with rating R: " + length);
		length = dvdlist.getDVDsByRating("pg-13").split("\n").length;
		System.out.println("Length of movies with rating PG-13:" + length + " Movie: " + dvdlist.getDVDsByRating("PG-13"));
		dvdlist.addOrModifyDVD("Avengers", "R", "230");
		length = dvdlist.getDVDsByRating("R").split("\n").length;
		System.out.println("Length of movies with rating R: " + length + " Movie: " + dvdlist.getDVDsByRating("R"));
		length = dvdlist.getDVDsByRating("PG-13").split("\n").length;
		String[] splits = dvdlist.getDVDsByRating("PG-13").split("\n");
		System.out.println("Length of movies with rating PG-13: " + length + " Movie: " + dvdlist.getDVDsByRating("PG-13"));
	}
}
