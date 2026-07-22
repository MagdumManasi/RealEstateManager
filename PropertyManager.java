import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PropertyManager {

    private List<Property> properties = new ArrayList<>();

    // Add Property
    public void addProperty(Property property) {
        properties.add(property);
        System.out.println("Property Added Successfully!");
    }

    // View All Properties
    public void viewProperties() {

        if (properties.isEmpty()) {
            System.out.println("No Properties Available.");
            return;
        }

        System.out.println("\n----- Property List -----");

        for (Property p : properties) {
            System.out.println("ID      : " + p.id());
            System.out.println("Owner   : " + p.owner());
            System.out.println("City    : " + p.city());
            System.out.println("Price   : " + p.price());
            System.out.println("-------------------------");
        }
    }

    // Search Property by City
    public void searchByCity(String city) {

        List<Property> result = properties.stream()
                .filter(p -> p.city().equalsIgnoreCase(city))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("No Property Found.");
        } else {
            System.out.println("\nProperties Found:");

            for (Property p : result) {
                System.out.println(p);
            }
        }
    }

    // Filter Property by Price
    public void filterByPrice(double maxPrice) {

        List<Property> result = properties.stream()
                .filter(p -> p.price() <= maxPrice)
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("No Property Found.");
        } else {
            System.out.println("\nProperties within Price Range:");

            for (Property p : result) {
                System.out.println(p);
            }
        }
    }

    // Sort Property by Price
    public void sortByPrice() {

        if (properties.isEmpty()) {
            System.out.println("No Properties Available.");
            return;
        }

        System.out.println("\nProperties Sorted by Price:");

        List<Property> sortedList = properties.stream()
                .sorted(Comparator.comparingDouble(Property::price))
                .collect(Collectors.toList());

        for (Property p : sortedList) {
            System.out.println(p);
        }
    }

    // Delete Property
    public void deleteProperty(int id) {

        boolean removed = properties.removeIf(p -> p.id() == id);

        if (removed) {
            System.out.println("Property Deleted Successfully!");
        } else {
            System.out.println("Property Not Found!");
        }
    }
}