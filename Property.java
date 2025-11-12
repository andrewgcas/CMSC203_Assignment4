/*
 * Class: CMSC203 
 * Instructor:Monshi
 * Description: Property class
 * Due: 11/12/25
 * Platform/compiler:
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Andrew Castro
*/
public class Property extends Object{
	private String city;
	private String owner;
	private Plot plot;
	private String propertyName;
	private double rentAmount;
	
	public Property(){
		this.city = "";
		this.owner = "";
		this.propertyName = "";
		this.rentAmount = 0.0;
		this.plot = new Plot();
	}
	
	public Property(String propertyName, String city, double rentAmount, String owner) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot();
	}
	
	public Property(String propertyName, String city, double rentAmount, String owner, int x, int y, int width, int depth) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		plot = new Plot(x,y,width,depth);
	}
	
	public Property(Property otherProperty) {
		this.city = otherProperty.city;
		this.owner = otherProperty.owner;
		this.propertyName = otherProperty.propertyName;
		this.rentAmount = otherProperty.rentAmount;
		this.plot = new Plot(otherProperty.plot);
		
	}
	
	public String getCity() {
		return city;
	}
	
	public String getOwner() {
		return owner;
	}
	
	public Plot getPlot() {
		return new Plot(plot.getX(),plot.getY(),plot.getWidth(),plot.getDepth());
	}
	
	public String getPropertyName() {
		return propertyName;
	}
	
	public double getRentAmount() {
		return rentAmount;
	}
	
	@Override
	public String toString() {
		return propertyName+","+city+","+owner+","+rentAmount;
	}
}
