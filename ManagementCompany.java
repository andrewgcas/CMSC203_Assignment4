/*
 * Class: CMSC203 
 * Instructor:Monshi
 * Description: Management Company
 * Due: 11/12/25
 * Platform/compiler:
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Andrew Castro
*/

public class ManagementCompany extends Object{

	static final int MAX_PROPERTY=5;
	private double mgmFeePer;
	static final int MGMT_DEPTH=10;
	static final int MGMT_WIDTH=10;
	private String name;
	private int numberOfProperties;
	private Plot plot;
	private Property[] properties; 
	private String taxID;
	
	public ManagementCompany() {
		this.mgmFeePer = 0.0;
		this.name = "";
		this.numberOfProperties = 0;
		this.taxID = "";
		this.properties = new Property[MAX_PROPERTY];
		this.plot = new Plot(0,0,MGMT_WIDTH,MGMT_DEPTH);
	}
	
	public ManagementCompany(String name, String taxID, double mgmFee) {
		this.name = name;
		this.taxID = taxID;
		this.mgmFeePer = mgmFee;
		this.plot = new Plot(0,0,MGMT_WIDTH,MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
	}
	public ManagementCompany(String name, String taxID, double mgmFee, int x, int y, int width, int depth) {
		this.name = name;
		this.taxID = taxID;
		this.mgmFeePer = mgmFee;
		this.plot = new Plot(x,y,width,depth);
		this.properties = new Property[MAX_PROPERTY];
	}
	public ManagementCompany(ManagementCompany otherCompany) {
		this.name = otherCompany.name;
		this.taxID = otherCompany.taxID;
		this.mgmFeePer = otherCompany.mgmFeePer;
	}
	
	public int addProperty(String name, String city, double rent, String owner) {
		if(numberOfProperties > MAX_PROPERTY) {
			return -1;
		}
		
		Property newProperty = new Property(name,city,rent,owner);
		
		if(newProperty == null) {
			return -2;
		}
		if(!plot.encompasses(newProperty.getPlot())) {
			return -3;
		}
		
		for(int i = 0; i < numberOfProperties; i++) {
			if(properties[i] != null && properties[i].getPlot().overlaps(newProperty.getPlot())) {
				return -4;
			}
		}
		
		properties[numberOfProperties] = newProperty;
		numberOfProperties++;
		
		return numberOfProperties - 1;
		
	}
	
	public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth) {
		if(numberOfProperties > MAX_PROPERTY) {
			return -1;
		}
		
		Property newProperty = new Property(name,city,rent,owner,x,y,width,depth);
		
		if(newProperty == null) {
			return -2;
		}
		if(!plot.encompasses(newProperty.getPlot())) {
			return -3;
		}
		
		for(int i = 0; i < numberOfProperties; i++) {
			if(properties[i] != null && properties[i].getPlot().overlaps(newProperty.getPlot())) {
				return -4;
			}
		}
		
		properties[numberOfProperties] = newProperty;
		numberOfProperties++;
		
		return numberOfProperties - 1;
		
	}
	
	public int addProperty(Property property) {
		if(numberOfProperties > MAX_PROPERTY) {
			return -1;
		}
		
		if(property == null) {
			return -2;
		}
		if(!plot.encompasses(property.getPlot())) {
			return -3;
		}
		
		for(int i = 0; i < numberOfProperties; i++) {
			if(properties[i] != null && properties[i].getPlot().overlaps(property.getPlot())) {
				return -4;
			}
		}
		
		properties[numberOfProperties] = property;
		numberOfProperties++;
		
		return numberOfProperties - 1;
	}
	
	public Property getHighestRentProperty() {
		Property highest = properties[0];
		for(int i = 0; i < numberOfProperties;i++) {
			if(properties[i] != null && highest.getRentAmount() > properties[i].getRentAmount()) {
				highest = properties[i];
			}
		}
		return highest;
	}
	
	private int getHighestRentPropertyIndex() {
		Property highest = properties[0];
		int index = 0;
		for(int i = 0; i < numberOfProperties;i++) {
			if(properties[i] != null && highest.getRentAmount() > properties[i].getRentAmount()) {
				highest = properties[i];
				index = i;
			}
		}
		return index;
	}
	
	public double getMgmFeePer() {
		return mgmFeePer;
	}
	
	public String getName() {
		return name;
	}
	
	public Plot getPlot() {
		return plot;
	}
	
	public Property[] getProperties() {
		return properties;
	}
	
	public int getPropertiesCount() {
		return numberOfProperties;
	}
	
	public String getTaxID() {
		return taxID;
	}
	
	public double getTotalRent() {
		double totalRent = 0.0;
		
		for(int i = 0; i < numberOfProperties;i++) {
			if(properties[i] != null) {
				totalRent += properties[i].getRentAmount();
			}
			
		}
		return totalRent;
	}
	
	public boolean isManagmentFeeValid() {
		if(mgmFeePer >= 0 && mgmFeePer <=100) {
			return true;
		}
		return false;
	}
	
	public boolean isPropertiesFull() {
		if(numberOfProperties == MAX_PROPERTY) {
			return true;
		}
		return false;
	}
	
	public void removeLastProperty() {
		if(numberOfProperties > 0) {
			properties[numberOfProperties-1]=null;
			
		}
	}
	
	@Override
	public String toString() {
		double totalFee;
		
		
		String string = "List of the properties for "+ name +", taxID: "+ taxID+"\n";
		string +="______________________________________________________\n";
		
		for(int i = 0; i < numberOfProperties;i++) {
			if(properties[i] != null) {
				string +=properties[i].toString()+"\n";
			}
			
		}
		string +="______________________________________________________\n\n";
		
		totalFee = getTotalRent() *(mgmFeePer/100);
		string += " total management Fee: "+totalFee;
		
		return string;
	}
}
