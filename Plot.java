/*
 * Class: CMSC203 
 * Instructor:Monshi
 * Description: Plot class
 * Due: 11/12/25
 * Platform/compiler:
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Andrew Castro
*/
public class Plot extends Object{

	private int depth;
	private int width;
	private int x;
	private int y;
	
	/**
	 * default plot with width and depth of 1
	 */
	public Plot() {
		width = 1;
		depth = 1;
	}
	/**
	 * Creates a plot using give values
	 * @param x x coordinate
	 * @param y y coordinate
	 * @param width holds value of width
	 * @param depth holds value of depth
	 */
	public Plot(int x, int y, int width, int depth) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.depth = depth;
	}
	
	
	public Plot(Plot otherPlot) {
		this.x = otherPlot.x;
		this.y = otherPlot.y;
		this.depth = otherPlot.depth;
		this.width = otherPlot.width;
	}
	
	public boolean encompasses(Plot plot) {
		if(plot ==null) {
			return false;
		}
		int left = this.x;
		int right = this.x+this.width;
		int top = this.y;
		int bottom = this.y + this.depth;
		
		int otherLeft = plot.getX();
		int otherRight = plot.getX()+plot.getWidth();
		int otherTop = plot.getY();
		int otherBottom = plot.getY() + plot.getDepth();
		
		if(left <= otherLeft && otherRight <= right &&
			top <= otherTop && otherBottom <= bottom) {
			return true;
		}
		return false;
	}
	
	public int getDepth() {
		return this.depth;
	}
	
	public int getWidth() {
		return this.width;
	}
	
	public int getX() {
		return this.x;
	}
	
	public int getY() {
		return this.y;
	}
	
	public boolean overlaps(Plot plot) {
		if(plot == null) {
			return false;
		}
		int left = this.x;
		int right = this.x+this.width;
		int top = this.y;
		int bottom = this.y+this.depth;
		
		int otherLeft = plot.getX();
		int otherRight = plot.getX() + plot.getWidth();
		int otherTop = plot.getY();
		int otherBottom = plot.getY() + plot.getDepth();
		
		if(right <= otherLeft || left >= otherRight ||
			top >= otherBottom || bottom <= otherTop) {
			return false;
		}else {
			return true;
		}
	}
	
	public void setDepth(int depth) {
		this.depth = depth;
	}
	
	public void setWidth(int width) {
		this.width = width;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	
	public void setY(int y) {
		this.y = y;
	}
	
	@Override
	public String toString() {
		return x+","+y+","+width+","+depth;
	}

}
