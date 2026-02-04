package TexiBookingSystem;

public class Taxi {
	private int id;
	private int earnings=0;
	private boolean onTheWay;
	private int point;
	private int availableTime= 9;

	public Taxi(int id,int earnings, boolean onTheWay, int point) {
		this.id= id;
		this.earnings=earnings;
		this.onTheWay= onTheWay;
		this.point= point;
		
		
		
		
	}

	public int getAvailableTime() {
		return availableTime;
	}

	public void setAvailableTime(int availableTime) {
		this.availableTime = availableTime;
	}

	public int getEarnings() {
		return earnings;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setEarnings(int earnings) {
		this.earnings = earnings;
	}

	public boolean isOnTheWay() {
		return onTheWay;
	}

	public void setOnTheWay(boolean onTheWay) {
		this.onTheWay = onTheWay;
	}

	public int getPoint() {
		return point;
	}

	public void setPoint(int point) {
		this.point = point;
	}

}
