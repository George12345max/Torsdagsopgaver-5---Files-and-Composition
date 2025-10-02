package task3;

// 3.g Main class
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 3.g Instantiate three rooms
        Room room1 = new Room(2, 1);
        Room room2 = new Room(3, 2);
        Room room3 = new Room(1, 3);

        // 3.h Add rooms to a collection
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(room1);
        rooms.add(room2);
        rooms.add(room3);

        // 3.i Instantiate a building with the rooms
        Building building = new Building(rooms, 2);

        // Test 3.j methods
        System.out.println("Total lamps: " + countLampsInBuilding(building));
        System.out.println("Total windows: " + countWindowsInBuilding(building));
        System.out.println("Total rooms: " + countRoomsInBuilding(building));
        // Test 3.k isNormal
        System.out.println("Is building normal? " + isNormal(building));
    }

    // Create an abnormal building
    public static int countLampsInBuilding(Building building) {
        int totalLamps = 0;
        for (Room room : building.getRooms()) {
            totalLamps += room.getNumberOfLamps();
        }
        return totalLamps;
    }

    // 3.j Static methods
    public static int countWindowsInBuilding(Building building) {
        int totalWindows = 0;
        for (Room room : building.getRooms()) {
            totalWindows += room.getNumberOfWindows();
        }
        return totalWindows;
    }

    // Count rooms
    public static int countRoomsInBuilding(Building building) {
        return building.getRooms().size();
    }

    //3.k Check if building is normal
    public static boolean isNormal(Building building) {
        return building.getNumberOfFloors() <= building.getRooms().size();
    }
}
