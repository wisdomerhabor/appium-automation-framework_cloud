package utilities;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;

import io.appium.java_client.AppiumDriver;


public class DataProviderUtils extends AppiumUtils{

	public DataProviderUtils(AppiumDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	// 2D object (row and columns) data provider
	@DataProvider(name = "ex_formData")
	public static Object[][] getformData() {
		// Initialize and return new 2D ([][]) object with key value pairs in curly braces
		return new Object[][] {
			{"Wisdom Erhabor","female","Australia"}, // single iteration / with single row and 2 or more columns data
			{"Mr Erhabor","male","Argentina"}, // row 2 - iteration 2
			{"Mrs Erhabor","female","Australia"}
		};
	}
	
	// JSON Data Provider
	@DataProvider(name="jsonDataN") // Non dynamic
	public static Object[][] getJsonDataNondynamic() throws IOException {
		
		// Initailize the get properties method which will return properties file
		p = getProperties();
		String jsonDataFile = p.getProperty("jsonDataFile"); // get jsonDataFile
		
		// get the returned dataMap from our utility class
		List<HashMap<String, String>> dataMap = getJsonData(jsonDataFile);
		
		// Initialize and return new 2D ([][]) object with key value pairs in curly braces
		return new Object[][] {
			{dataMap.get(0)},
			{dataMap.get(1)},
			{dataMap.get(2)}
		};
	}
	
	// This is a DataProvider method named "jsonData"
	// It will be used to supply test data to your TestNG tests
	@DataProvider(name = "jsonData")
	public static Object[][] getJsonData() throws IOException {

	    // Step 1: Load configuration from a properties file
	    // This helps you avoid hardcoding file paths or other settings
	    p = getProperties();  // Assume this method loads a .properties file

	    // Step 2: Get the value of the "jsonDataFile" key from the properties
	    // This will return the path to your JSON data file
	    String jsonDataFile = p.getProperty("jsonDataFile");

	    // Step 3: Read and parse the JSON data into a List of HashMaps
	    // Each HashMap represents a single test case (a row of data)
	    List<HashMap<String, String>> dataMap = getJsonData(jsonDataFile);

	    // Step 4: Create a blank 2D Object array to hold the test data
	    // The size of this array is based on how many entries were in the JSON
	    Object[][] data = new Object[dataMap.size()][1];

	    // Step 5: Fill the Object array with the HashMaps from dataMap
	    // Each row in the array contains one test case (one HashMap)
	    for (int i = 0; i < dataMap.size(); i++) {
	    	// i = row
	        data[i][0] = dataMap.get(i);
	    }

	    // Step 6: Return the completed 2D Object array
	    // TestNG will use this to run your test multiple times
	    return data;
	}

	
}
