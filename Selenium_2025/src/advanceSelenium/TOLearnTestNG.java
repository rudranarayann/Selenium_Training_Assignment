package advanceSelenium;

import org.testng.Reporter;
import org.testng.annotations.Test;



public class TOLearnTestNG {// TestNg class

	@Test
	public void cricbuzz() {// Test Case
		Reporter.log("CricBuzz got Executed",true);
	}
	
	@Test
	public void robbinBaskin() {
		Reporter.log("RobbinBiskin got Executed",true);
	}
	
	@Test
	public void ammazon() {
		Reporter.log("Ammazon got Executed",true);
	}

}
