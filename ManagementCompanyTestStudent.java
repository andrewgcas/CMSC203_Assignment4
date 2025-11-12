import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ManagementCompanyTestStudent {
	private ManagementCompany testMC;
	private Property prop1,prop2,prop3,prop4,prop5;
	
	@BeforeEach
	void setUp() {
		testMC = new ManagementCompany("Main","123456789",10.0);
		prop1 = new Property("One", "Town", 2500.0,"Joe",1,1,2,2);
		prop2 = new Property("Two","Town",3500.0,"Billy",4,1,2,2);
		prop3 = new Property("Three", "Town", 4000.0,"Bob",1,4,2,2);
		prop4 = new Property("Four","Town",4500.0,"Bill",4,4,2,2);
		prop5 = new Property("Five","Twon",5000.0,"Bo",7,1,2,2);
	}
	
	@Test
	public void TestaddProperty() {
		int index = testMC.addProperty(prop1);
		assertEquals(0,index);
	}
	
	@Test
	public void testPropertiesFull() {
		testMC.addProperty(prop1);
		testMC.addProperty(prop2);
		testMC.addProperty(prop3);
		testMC.addProperty(prop4);
		testMC.addProperty(prop5);
		assertTrue(testMC.isPropertiesFull());
	}
	
	@Test
	public void testGetTotalRent() {
		testMC.addProperty(prop1);
		testMC.addProperty(prop2);
		assertEquals(6000.0,testMC.getTotalRent(),0.01);
	}
	

}
