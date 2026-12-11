package com.techforge.jdbc;
import java.sql.Connection;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        VehicleDAO obj = new VehicleDAO();

        boolean run = true;
        while (run) {
            System.out.println("\n VEHICLE JDBC MENU");
            System.out.println("1. Display all vehicle details");
            System.out.println("2. Add vehicle details");
            System.out.println("3. Update vehicle details");
            System.out.println("4. Update Challan details");
            System.out.println("5. Delete vehicle details");
            System.out.println("0. Exit");

            int ch = readInt("Choice: ");
            switch (ch) {

                case 1 -> obj.displayAll();

                case 2 -> {
                    int Vehicle_id = readInt("Vehicle ID: ");
                    String Brand = readText("Brand: ");
                    int Chais_number = readInt("Chassis Number: ");
                    int Total_challans = readInt("Total Challans: ");
                    String Challan_category = readText("Challan Category: ");
                    int Challan_category_amount = readInt("Challan Category Amount: ");
                    int Total_amount = readInt("Total Amount: ");
                    String Vehicle_owner_name = readText("Vehicle Owner Name: ");
                    String Vehicle_owner_mobile_no = readText("Vehicle Owner Mobile No: ");

                    obj.add(Vehicle_id, Brand, Chais_number, Total_challans, Challan_category, Challan_category_amount, Total_amount, Vehicle_owner_name, Vehicle_owner_mobile_no);
                }

                case 3 -> {
                    int Vehicle_id = readInt("Vehicle ID: ");
                    String Brand = readText("Brand: ");
                    String Vehicle_owner_name = readText("Vehicle Owner Name: ");
                    String Vehicle_owner_mobile_no = readText("Vehicle Owner Mobile No: ");
                    int Total_amount = readInt("Total Amount: ");

                    obj.updateVehicle(Vehicle_id, Brand, Vehicle_owner_name, Vehicle_owner_mobile_no, Total_amount);
                }

                case 4 -> {
                    int Vehicle_id = readInt("Vehicle ID: ");
                    int Chais_number = readInt("Chassis Number: ");
                    int Total_challans = readInt("Total Challans: ");
                    String Challan_category = readText("Challan Category: ");
                    int Challan_category_amount = readInt("Challan Category Amount: ");

                    obj.updateChallan(Vehicle_id, Chais_number, Total_challans, Challan_category, Challan_category_amount);
                }

                case 5 -> {
                    int Vehicle_id = readInt("Vehicle ID to delete: ");
                    obj.delete(Vehicle_id);
                }

                case 0 -> {
                    run = false;
                    System.out.println("Exiting...");
                }

                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }

    private static String readText(String prompt) {
        Scanner sc = new Scanner(System.in);
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }
}
