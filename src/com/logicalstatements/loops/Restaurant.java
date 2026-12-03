package com.logicalstatements.loops;

import java.util.Scanner;

public class Restaurant {

	// Food Ordering System
	// Using nested switch case and do-while loop

	public static void main(String[] args) {

		System.out.println("========================================");
		System.out.println("       WELCOME TO DEVARAKONDA'S");
		System.out.println("             RESTAURANT");
		System.out.println("========================================");

		Scanner sc = new Scanner(System.in);

		double vegCost = 0;
		double nonVegCost = 0;
		double vegStarterCost = 0;
		double nonVegStarterCost = 0;
		double dessertCost = 0;

		double totalCost = 0;
		double cgst = 0;
		double sgst = 0;
		double gst = 0;
		double finalBill = 0;

		String yn = "";

		do {
			// MAIN RESTAURANT MENU

			System.out.println("\n========== MAIN MENU ==========");
			System.out.println("veg          - Veg Biryani");
			System.out.println("nonveg       - Non-Veg Biryani");
			System.out.println("vegstarter   - Veg Starters");
			System.out.println("nonvegstarter- Non-Veg Starters");
			System.out.println("dessert      - Desserts");
			System.out.println("================================");

			System.out.println("\nEnter the Category:");
			String catg = sc.next();

			switch (catg) {

			// =================================
			// VEG BIRYANI
			// =================================

			case "veg" -> {

				do {

					System.out.println("\n========== VEG BIRYANI MENU ==========");
					System.out.println("pb - Paneer Biryani       : Rs.450");
					System.out.println("mb - Mushroom Biryani     : Rs.450");
					System.out.println("vb - Veg Biryani          : Rs.400");
					System.out.println("======================================");

					System.out.println("Enter Veg Item Code:");
					String vegItem = sc.next();

					switch (vegItem) {

					case "pb" -> {
						System.out.println("Paneer Biryani");
						System.out.println("Cost : 450");
						double pbCost = 450;
						vegCost = vegCost + pbCost;
					}

					case "mb" -> {
						System.out.println("Mushroom Biryani");
						System.out.println("Cost : 450");
						double mbCost = 450;
						vegCost = vegCost + mbCost;
					}

					case "vb" -> {
						System.out.println("Veg Biryani");
						System.out.println("Cost : 400");
						double vbCost = 400;
						vegCost = vegCost + vbCost;
					}

					default -> System.out.println("Item not available");

					}

					System.out.println("Total Veg Cost : " + vegCost);

					System.out.println("Continue with Veg Items? y/n");
					yn = sc.next();

				} while (yn.equalsIgnoreCase("y"));
			}

			// =================================
			// NON-VEG BIRYANI
			// =================================

			case "nonveg" -> {

				do {

					System.out.println("\n======= NON-VEG BIRYANI MENU =======");
					System.out.println("cb  - Chicken Biryani         : Rs.500");
					System.out.println("mb  - Mutton Biryani          : Rs.700");
					System.out.println("scb - Special Chicken Biryani : Rs.600");
					System.out.println("===================================");

					System.out.println("Enter Non-Veg Item Code:");
					String nonVegItem = sc.next();

					switch (nonVegItem) {

					case "cb" -> {
						System.out.println("Chicken Biryani");
						System.out.println("Cost : 500");
						double cbCost = 500;
						nonVegCost = nonVegCost + cbCost;
					}

					case "mb" -> {
						System.out.println("Mutton Biryani");
						System.out.println("Cost : 700");
						double mbCost = 700;
						nonVegCost = nonVegCost + mbCost;
					}

					case "scb" -> {
						System.out.println("Special Chicken Biryani");
						System.out.println("Cost : 600");
						double scbCost = 600;
						nonVegCost = nonVegCost + scbCost;
					}

					default -> System.out.println("Item not available");

					}

					System.out.println("Total Non-Veg Cost : " + nonVegCost);

					System.out.println("Continue with Non-Veg Items? y/n");
					yn = sc.next();

				} while (yn.equalsIgnoreCase("y"));
			}

			// =================================
			// VEG STARTERS
			// =================================

			case "vegstarter" -> {

				do {

					System.out.println("\n========== VEG STARTERS MENU ==========");
					System.out.println("vp - Veg Paneer          : Rs.180");
					System.out.println("vc - Veg Crispy          : Rs.150");
					System.out.println("gm - Gobi Manchurian     : Rs.160");
					System.out.println("=======================================");

					System.out.println("Enter Veg Starter Code:");
					String vegStarter = sc.next();

					switch (vegStarter) {

					case "vp" -> {
						System.out.println("Veg Paneer");
						System.out.println("Cost : 180");
						double vpCost = 180;
						vegStarterCost = vegStarterCost + vpCost;
					}

					case "vc" -> {
						System.out.println("Veg Crispy");
						System.out.println("Cost : 150");
						double vcCost = 150;
						vegStarterCost = vegStarterCost + vcCost;
					}

					case "gm" -> {
						System.out.println("Gobi Manchurian");
						System.out.println("Cost : 160");
						double gmCost = 160;
						vegStarterCost = vegStarterCost + gmCost;
					}

					default -> System.out.println("Item not available");

					}

					System.out.println("Total Veg Starter Cost : " + vegStarterCost);

					System.out.println("Continue with Veg Starters? y/n");
					yn = sc.next();

				} while (yn.equalsIgnoreCase("y"));
			}

			// =================================
			// NON-VEG STARTERS
			// =================================

			case "nonvegstarter" -> {

				do {

					System.out.println("\n======= NON-VEG STARTERS MENU =======");
					System.out.println("cc - Chicken 65          : Rs.250");
					System.out.println("tc - Tandoori Chicken    : Rs.350");
					System.out.println("cm - Chicken Manchurian  : Rs.280");
					System.out.println("====================================");

					System.out.println("Enter Non-Veg Starter Code:");
					String nonVegStarter = sc.next();

					switch (nonVegStarter) {

					case "cc" -> {
						System.out.println("Chicken 65");
						System.out.println("Cost : 250");
						double ccCost = 250;
						nonVegStarterCost = nonVegStarterCost + ccCost;
					}

					case "tc" -> {
						System.out.println("Tandoori Chicken");
						System.out.println("Cost : 350");
						double tcCost = 350;
						nonVegStarterCost = nonVegStarterCost + tcCost;
					}

					case "cm" -> {
						System.out.println("Chicken Manchurian");
						System.out.println("Cost : 280");
						double cmCost = 280;
						nonVegStarterCost = nonVegStarterCost + cmCost;
					}

					default -> System.out.println("Item not available");

					}

					System.out.println("Total Non-Veg Starter Cost : " + nonVegStarterCost);

					System.out.println("Continue with Non-Veg Starters? y/n");
					yn = sc.next();

				} while (yn.equalsIgnoreCase("y"));
			}

			// =================================
			// DESSERTS
			// =================================

			case "dessert" -> {

				do {

					System.out.println("\n========== DESSERT MENU ==========");
					System.out.println("ic - Ice Cream                  : Rs.100");
					System.out.println("bc - Brownie with Chocolate     : Rs.150");
					System.out.println("gj - Gulab Jamun                : Rs.80");
					System.out.println("cp - Caramel Pudding            : Rs.120");
					System.out.println("rm - Rasmalai                   : Rs.100");
					System.out.println("=================================");

					System.out.println("Enter Dessert Code:");
					String dessert = sc.next();

					switch (dessert) {

					case "ic" -> {
						System.out.println("Ice Cream");
						System.out.println("Cost : 100");
						double icCost = 100;
						dessertCost = dessertCost + icCost;
					}

					case "bc" -> {
						System.out.println("Brownie with Chocolate");
						System.out.println("Cost : 150");
						double bcCost = 150;
						dessertCost = dessertCost + bcCost;
					}

					case "gj" -> {
						System.out.println("Gulab Jamun");
						System.out.println("Cost : 80");
						double gjCost = 80;
						dessertCost = dessertCost + gjCost;
					}

					case "cp" -> {
						System.out.println("Caramel Pudding");
						System.out.println("Cost : 120");
						double cpCost = 120;
						dessertCost = dessertCost + cpCost;
					}

					case "rm" -> {
						System.out.println("Rasmalai");
						System.out.println("Cost : 100");
						double rmCost = 100;
						dessertCost = dessertCost + rmCost;
					}

					default -> System.out.println("Item not available");

					}

					System.out.println("Total Dessert Cost : " + dessertCost);

					System.out.println("Continue with Desserts? y/n");
					yn = sc.next();

				} while (yn.equalsIgnoreCase("y"));
			}

			// =================================
			// DEFAULT CATEGORY
			// =================================

			default -> System.out.println("Category not available");

			}

			System.out.println("\nCurrent Total Item Cost : "
					+ (vegCost + nonVegCost + vegStarterCost + nonVegStarterCost + dessertCost));

			System.out.println("\nContinue with another Category? y/n");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));

		// =================================
		// TOTAL BILL CALCULATION
		// =================================

		totalCost = vegCost + nonVegCost + vegStarterCost + nonVegStarterCost + dessertCost;

		// GST Calculation (Assumed 5%)

		cgst = totalCost * 0.025;
		sgst = totalCost * 0.025;

		gst = cgst + sgst;

		finalBill = totalCost + gst;

		// =================================
		// FINAL BILL DISPLAY
		// =================================

		System.out.println("\n========================================");
		System.out.println("       DEVARAKONDA'S RESTAURANT");
		System.out.println("              FINAL BILL");
		System.out.println("========================================");

		System.out.printf("Veg Biryani Cost        : Rs. ", vegCost);
		System.out.printf("Non-Veg Biryani Cost    : Rs. ", nonVegCost);
		System.out.printf("Veg Starter Cost        : Rs. ", vegStarterCost);
		System.out.printf("Non-Veg Starter Cost    : Rs. ", nonVegStarterCost);
		System.out.printf("Dessert Cost            : Rs. ", dessertCost);

		System.out.println("----------------------------------------");

		System.out.printf("Total Item Cost         : Rs. ", totalCost);
		System.out.printf("CGST (2.5%)             : Rs. ", cgst);
		System.out.printf("SGST (2.5%)             : Rs. ", sgst);
		System.out.printf("Total GST (5%)          : Rs. ", gst);

		System.out.println("----------------------------------------");

		System.out.printf("FINAL BILL              : Rs. ", finalBill);

		System.out.println("========================================");
		System.out.println("       THANK YOU! VISIT AGAIN");
		System.out.println("========================================");

	}
}
