package app.student;

public class Student {
    private int id;
    private String name;
    private String roll;
    private String loc;
    
    
	public Student(int id, String name, String roll, String loc) {
		this.id = id;
		this.name = name;
		this.roll = roll;
		this.loc = loc;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRoll() {
		return roll;
	}
	public void setRoll(String roll) {
		this.roll = roll;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
    
    
}

