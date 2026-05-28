package testing;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import dvdapp.DVDCollectionTester;

@RunWith(Suite.class)@SuiteClasses({
	DVDTester.class, DVDCollectionTester.class
})
public class AllTests {
}
