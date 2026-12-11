import java.util.LinkedList;

class BusRoute {
    private final LinkedList<String> stops = new LinkedList<>();
    void addFirst(String stop) {
        stops.addFirst(stop);
        System.out.println("Added at beginning: " + stop);
    }
    void addLast(String stop) {
        stops.addLast(stop);
        System.out.println("Added at end: " + stop);
    }
    void addAt(int index, String stop) {
        if (index < 0 || index > stops.size()) {
            System.out.println("Invalid insertion position: " + index);
            return;
        }
        stops.add(index, stop);
        System.out.println("Added at index " + index + ": " + stop);
    }
    void remove(String stop) {
        System.out.println(stops.remove(stop)
                ? "Removed: " + stop : "Stop not found: " + stop);
    }
    void removeAt(int index) {
        if (index < 0 || index >= stops.size()) {
            System.out.println("Invalid removal position: " + index);
            return;
        }
        System.out.println("Removed at index " + index + ": " + stops.remove(index));
    }
    void search(String stop) {
        int index = stops.indexOf(stop);
        System.out.println(index >= 0 ? stop + " found at index " + index
                : "Stop not found: " + stop);
    }
    void display() { System.out.println("Route: " + String.join(" -> ", stops)); }
}

public class BusRouteDemo {
    public static void main(String[] args) {
        BusRoute route = new BusRoute();
        System.out.println("--- Bus Route (zero-based positions) ---");
        route.addLast("Majestic");
        route.addLast("Jayanagar");
        route.addFirst("City Station");
        route.addAt(2, "Town Hall");
        route.display();
        route.search("Town Hall");
        route.search("Airport");
        route.remove("Town Hall");
        route.removeAt(0);
        route.remove("Airport");
        route.addAt(99, "Airport");
        route.removeAt(99);
        route.display();
    }
}
