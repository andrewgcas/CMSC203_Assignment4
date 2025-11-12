import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;

class PlotTestStudent {
	
	@Test
	void testDefault() {
		Plot p = new Plot();
		assertEquals(0, p.getX());
		assertEquals(0,p.getY());
		assertEquals(1,p.getWidth());
		assertEquals(1,p.getDepth());
	}
	
	
	
	@Test
	void testOverlaps() {
		Plot plotA =new Plot(0,0,4,4);
		Plot plotB = new Plot(2,2,4,4);
		Plot plotC = new Plot(4,0,2,2); 
		assertTrue(plotA.overlaps(plotB));
		assertFalse(plotA.overlaps(plotC));
	}
	@Test
	void testEncompasses() {
		Plot one = new Plot(0,0,10,10);
		Plot two = new Plot(2,2,3,3);
		assertTrue(one.encompasses(two));
		assertFalse(two.encompasses(one));
	}
}
