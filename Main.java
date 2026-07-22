import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PropertyManager manager = new PropertyManager();

        int choice;

        do {

            System.out.println("\n========== Real Estate Property Manager ==========");
            System.out.println("1. Add Property");
            System.out.println("2. View Properties");
            System.out.println("3. Search Property by City");
            System.out.println("4. Filter Property by Price");
            System.out.println("5. Sort Properties by Price");
            System.out.println("6. Delete Property");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Property ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();

                    System.out.print("Enter City: ");
                    String city = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    Property property = new Property(id, owner, city, price);

                    manager.addProperty(property);

                    break;

                case 2:

                    manager.viewProperties();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter City Name: ");
                    String searchCity = sc.nextLine();

                    manager.searchByCity(searchCity);

                    break;

                case 4:

                    System.out.print("Enter Maximum Price: ");
                    double maxPrice = sc.nextDouble();

                    manager.filterByPrice(maxPrice);

                    break;

                case 5:

                    manager.sortByPrice();

                    break;

                case 6:

                    System.out.print("Enter Property ID to Delete: ");
                    int deleteId = sc.nextInt();

                    manager.deleteProperty(deleteId);

                    break;

                case 7:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 7);

        sc.close();
    }
}