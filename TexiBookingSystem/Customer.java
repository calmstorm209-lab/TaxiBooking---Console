package TexiBookingSystem;

import java.util.ArrayList;
import java.util.List;

public class Customer {
	private String name;
	private int id;
	private int point;
	private int desPoint;
	private String passWord;
	
	List<String> myJourneyDetails= new ArrayList<>();
	
	

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getMyJourneyDetails() {
		return myJourneyDetails;
	}

	public void setMyJourneyDetails(List<String> myJourneyDetails) {
		this.myJourneyDetails = myJourneyDetails;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPassWord() {
		return passWord;
	}

	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}

	public int getPoint() {
		return point;
	}

	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void setPoint(int point) {
		this.point = point;
	}

	public int getDesPoint() {
		return desPoint;
	}

	public void setDesPoint(int desPoint) {
		this.desPoint = desPoint;
	}

	

}
