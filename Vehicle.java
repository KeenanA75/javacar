
public class Vehicle {

	//Keenan Alexander
	private String name;
	private int cyln;
	private String owner;
	
	//default
	public Vehicle()
	{
		name = "none";
		cyln = 0;
		owner = "none";	
	}
	
	public Vehicle (String xname, int xcyln, String xowner) 
	{
	setname(xname);
	
	setcyln(xcyln);
	
	setowner(xowner);
	}
	
	//accessors
	
	public String getname()
	{
		return name;
	}
	
	public int getcyln()
	{
		if ( cyln >= 0)
		{
			return cyln;
		}
		else
		{
			System.out.println("Invalid cyln");
		}
		return cyln;
			
	}
	
	public String getowner()
	{
		return owner;
	}
	
	//mutators 
	
	public void setname(String xname)
	{
	this.name = xname;	
	}
	
	public void setcyln(int xcyln)
	{
		this.cyln = xcyln;
	}
	public void setowner(String xowner)
	{
		this.owner = xowner;
	}
	
	// other methods
		public boolean equals(Vehicle v)
		{
			return this.name.equalsIgnoreCase(v.getname())
					&& this.cyln == v.getcyln()
					&& this.owner.equalsIgnoreCase(v.getowner());
		}
	
		public String toString()
		{
			return "vehicle name: "+this.name
					+"\nNumber oc cylinders is  : "+this.cyln
					+"\nOwner: $"+this.owner;
		}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
