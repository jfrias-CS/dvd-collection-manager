package testing;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;

import dvdapp.DVDCollectionTester;

import java.io.PrintWriter;

// Assuming your test classes are named DVDTest.class and DVDCollectionTest.class
// and are in the 'testing' package. You will need to import them:
// import testing.DVDTest;
// import testing.DVDCollectionTest;

public class TestRunner {

    public static void main(String[] args) {
        // 1. Create the Launcher (the entry point for the JUnit Platform)
        Launcher launcher = LauncherFactory.create();
        
        // 2. Create the Listener to capture results and failures
        SummaryGeneratingListener listener = new SummaryGeneratingListener();
        launcher.registerTestExecutionListeners(listener);

        // 3. Define the Discovery Request: Specify which classes to run
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                // Replace 'YourTestClass1.class' and 'YourTestClass2.class' with your actual test classes
                // You may need to import these classes if they are in a different package.
                .selectors(
                    DiscoverySelectors.selectClass(DVDTester.class),
                    DiscoverySelectors.selectClass(DVDCollectionTester.class) 
                )
                .build();

        // 4. Execute the tests
        launcher.execute(request);

        // 5. Output the results
        listener.getSummary().printTo(new PrintWriter(System.out));
        
        // Check if all tests passed
        boolean wasSuccessful = listener.getSummary().getTotalFailureCount() == 0;
        System.out.println("\nTests Successful: " + wasSuccessful);
    }
}