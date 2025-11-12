import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;

class PropertyTestStudent {

	@Test
	void testDefault() {
		Property p = new Property();
		assertEquals("",p.getPropertyName());
		assertEquals("",p.getCity());
		assertEquals("",p.getOwner());
		assertEquals(0.0,p.getRentAmount(),0.01);
		
	}
	
	@Test
	void testToString() {
		Property p = new Property("a","Town",2000.0,"John");
		assertEquals("a,Town,John,2000.0",p.toString());
	}

}
