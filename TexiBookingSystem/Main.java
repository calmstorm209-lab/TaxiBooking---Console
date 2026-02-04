package TexiBookingSystem;

import java.util.List;
import java.util.Scanner;

public class Main {
	public static int customerId = 0;

	public static void main(String[] args) {

		BookingManager bm = new BookingManager();

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of taxis");
		int totalTaxis = sc.nextInt();
		bm.allTaxis(totalTaxis);
		Customer cus = new Customer();

		while (true) {
			System.out.println(" === 1. SignUp ===");
			System.out.println(" === 2. Login ===");
			int choicee = sc.nextInt();

			switch (choicee) {
			case 1:
				System.out.println(" === Signup===");
				customerId++;
				System.out.println("Enter your name : ");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("Enter password: ");
				sc.nextLine();
				String password = sc.nextLine();

				cus.setName(name);
				cus.setPassWord(password);

				bm.getCustomers().add(cus);
				break;

			case 2:
				System.out.println(" === Login ===");
				System.out.println("Enter your name : ");
				sc.nextLine();
				String name1 = sc.nextLine();
				System.out.println("Enter password: ");
				sc.nextLine();
				String password1 = sc.nextLine();

				if (bm.getLogin(name1, password1)) {

					while (true) {
						System.out.println("\n=== 1. Book taxi ===");
						System.out.println("=== 2.View all taxi details ===");
						System.out.println("=== 3. View my details ===");
						System.out.println("=== 4. Logout ===");
						int choice = sc.nextInt();

						switch (choice) {
						case 1:

							System.out.println("Enter your present point ( Note: Don't play with input! )\n"
									+ "1. A \n2. B\n3. C\n4. D.\n5. E\n6. F");
							int prPoi = sc.nextInt();

							System.out.println("Enter your destinny point ( Note: Don't play with input! )\n"
									+ "1. A \n2. B\n3. C\n4. D.\n5. E\n6. F");
							int dePoi = sc.nextInt();

							System.out.println("Enter pickup time in 24hr format: ");
							int currTime = sc.nextInt();

							cus.setPoint(prPoi);
							cus.setDesPoint(dePoi);

							bm.bookTaxi(cus, currTime);

							break;

						case 2:

							List<Taxi> taxiList = bm.getAllTaxis();

							System.out.println("Taxi no       Earnings       Available in");
							for (Taxi taxi : taxiList) {
								System.out.println("  Taxi " + taxi.getId() + "          " + taxi.getEarnings() + "$"
										+ "             " + taxi.getAvailableTime());
							}
							break;

						case 3:
							List<Customer> cusLi = bm.getCustomers();

							for (Customer cuss : cusLi) {
								if (cuss.getPassWord().equals(cus.getPassWord())
										&& cuss.getPassWord().equals(cus.getPassWord())) {
									List<String> details = cuss.getMyJourneyDetails();

									for (String detail : details) {
										System.out.println(detail);
									}
								}
							}
							break;
						case 4:
							break;

						default:

							System.out.println("Need correct input");

						}
					}
				} else {
					System.out.println("First signup then coem !");
				}

			
			default:
				System.out.println("Need correct input");

			}
		}
	}

}
