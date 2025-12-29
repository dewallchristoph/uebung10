package p2;

public class String2 implements Editable {
	private String mainString;
	
	public String2(String s) {
		this.mainString = s;
	}
	
	public String getMainString() {
		return mainString;
	}
	
	public void setMainString(String mainString) {
		this.mainString = mainString;
	}
	
	@Override
	public void addPrefix(String s) {
		this.mainString = s + this.mainString;
	}
	
	@Override 
	public void addPostfix(String s) {
		this.mainString = this.mainString + s;
	}
	
	@Override 
	public String toString() {
		return mainString;
	}

}
