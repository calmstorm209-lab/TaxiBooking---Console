package TexiBookingSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookingManager {
	Scanner sc = new Scanner(System.in);

	List<Customer> customers = new ArrayList<>();
	List<Taxi> taxiLi = new ArrayList<>();

	public void allTaxis(int num) {
		for (int i = 1; i <= num; i++) {
			Taxi taxi = new Taxi(i, 0, false, 1);
			taxiLi.add(taxi);
		}
	}

	public void bookTaxi(Customer cus, int currentTime) {
		List<Taxi> nearList = new ArrayList<>();
		int minD = 6;

		for (Taxi taxi : taxiLi) {
			if (taxi.getAvailableTime() <= currentTime) {
				int distance = Math.abs(cus.getPoint() - taxi.getPoint());
				if (distance < minD) {
					minD = distance;
				}
			}
		}

		for (Taxi taxi : taxiLi) {
			if (taxi.getAvailableTime() <= currentTime) {
				int distance = Math.abs(cus.getPoint() - taxi.getPoint());
				if (distance == minD) {
					nearList.add(taxi);
				}
			}
		}

		int minEarning = Integer.MAX_VALUE;
		
		int minTime= 24;
		
		for (Taxi taxi : nearList) {
			
			if (taxi.getEarnings() < minEarning ) {
				minEarning = taxi.getEarnings();
				
				if( taxi.getAvailableTime()+(cus.getPoint()-taxi.getPoint())< minTime)
				minTime= taxi.getAvailableTime()+(cus.getPoint()-taxi.getPoint());
				
			}
			
		}

		Taxi selectedTaxi = null;
		for (Taxi taxi : nearList) {
			if (taxi.getEarnings() == minEarning&& taxi.getAvailableTime()+(cus.getPoint()-taxi.getPoint())==minTime) {
				selectedTaxi = taxi;
				break;
			}
		}

		int taxiReachTime = Math.abs(cus.getDesPoint() - cus.getPoint()) + minD;

		if (selectedTaxi == null) {
			System.out.println("No taxi available");
			return;

		}

		selectedTaxi.setOnTheWay(true);
		int billAmount = 0;

		String sayPoint = findPoint(selectedTaxi.getPoint());

		if (selectedTaxi.getAvailableTime() + minD > currentTime) {
			System.out.println("\nSorry ! our taxi will reach you in '" + (selectedTaxi.getAvailableTime() + minD)
					+ "'o clock\n        === please Wait ===\ncan you wait (1.Yes, I can wait book now/ 2. I want to cancel booking)");
			int choice = sc.nextInt();

			if (choice != 1) {
				System.out.println("Booking cancelled !");

			} else {
				System.out.println("Taxi " + selectedTaxi.getId() + " allocated from point " + sayPoint);

				System.out.println(selectedTaxi.getAvailableTime() + minD);
				System.out.println(currentTime);

				
				selectedTaxi.setPoint(cus.getDesPoint());

				if (minD > 0) {

					System.out.println("Taxi will pickup you in " + minD + " hours");
				} else {

					System.out.println("Taxi will pickup you now");
				}

				int reachTime = getTime(cus.getPoint(), cus.getDesPoint());
				billAmount = getprice(cus.getPoint(), cus.getDesPoint());


				selectedTaxi.setAvailableTime(currentTime+ reachTime);
				selectedTaxi.setEarnings(selectedTaxi.getEarnings() + billAmount);

				System.out.println("You will reach your destination in " + reachTime + " hour(s)\n");
				System.out.println("Your bill amount is $" + billAmount);
			}

		}

		else {
			System.out.println("Taxi " + selectedTaxi.getId() + " allocated from point " + sayPoint);

			System.out.println(selectedTaxi.getAvailableTime() + minD);
			System.out.println(currentTime);

			selectedTaxi.setPoint(cus.getDesPoint());

			if (minD > 0) {

				System.out.println("Taxi will pickup you in " + minD + " hours");
			} else {

				System.out.println("Taxi will pickup you now");
			}

			int reachTime = getTime(cus.getPoint(), cus.getDesPoint());
			billAmount = getprice(cus.getPoint(), cus.getDesPoint());
			
			

			selectedTaxi.setAvailableTime(currentTime+ reachTime);
			selectedTaxi.setEarnings(selectedTaxi.getEarnings() + billAmount);

			System.out.println("You will reach your destination in " + reachTime + " hour(s)\n");
			System.out.println("Your bill amount is $" + billAmount);
		}

		String startPoint = findPoint(cus.getPoint());
		String desPoint = findPoint(cus.getDesPoint());

		String fullDetails = startPoint + ", " + desPoint + "    " + billAmount;

		cus.getMyJourneyDetails().add(fullDetails);

	}

	public int getTime(int start, int end) {
		int time = Math.abs(end - start);
		return time;

	}

	public int getprice(int start, int end) {
		int ll = Math.abs(end - start);
		int price = ll * 15;

		return (100 + ((price - 5) * 10));
	}

	public String findPoint(int num) {
		switch (num) {

		case 1:
			return "A";
		case 2:
			return "B";
		case 3:
			return "C";
		case 4:
			return "D";
		case 5:
			return "E";
		case 6:
			return "F";

		}
		return null;
	}

	public boolean getLogin(String name, String pass) {
		for (Customer cuss : customers) {
			if (cuss.getName().equals(name) && cuss.getPassWord().equals(pass)) {
				System.out.println("Welcome back !");
				return true;
			} else {

				return false;
			}
		}
		return false;

	}

	public List<Taxi> getAllTaxis() {
		return taxiLi;
	}

	public List<Customer> getCustomers() {
		return customers;
	}

	public void setCustomers(List<Customer> customers) {
		this.customers = customers;
	}

	public List<Taxi> getTaxi() {
		return taxiLi;
	}

	public void setTaxi(List<Taxi> taxi) {
		this.taxiLi = taxi;
	}
}
