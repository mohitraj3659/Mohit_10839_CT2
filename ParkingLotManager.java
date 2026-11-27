import java.io.*;
import java.util.*;

// Custom Stack implementation using array
class VehicleStack {
    private String[] array;
    private int top;
    private int capacity;
    
    public VehicleStack(int capacity) {
        this.capacity = capacity;
        this.array = new String[capacity];
        this.top = -1;
    }
    
    public void push(String vehicle) {
        if (top < capacity - 1) {
            top++;
            array[top] = vehicle;
        }
    }
    
    public String pop() {
        if (top >= 0) {
            String vehicle = array[top];
            array[top] = null;
            top--;
            return vehicle;
        }
        return null;
    }
    
    public String peek() {
        if (top >= 0) {
            return array[top];
        }
        return null;
    }
    
    public int size() {
        return top + 1;
    }
    
    public boolean isEmpty() {
        return top == -1;
    }
    
    public boolean isFull() {
        return top == capacity - 1;
    }
    
    public boolean contains(String vehicle) {
        for (int i = 0; i <= top; i++) {
            if (array[i].equals(vehicle)) {
                return true;
            }
        }
        return false;
    }
    
    public int indexOf(String vehicle) {
        for (int i = 0; i <= top; i++) {
            if (array[i].equals(vehicle)) {
                return i;
            }
        }
        return -1;
    }
    
    public void removeAt(int index) {
        if (index >= 0 && index <= top) {
            for (int i = index; i < top; i++) {
                array[i] = array[i + 1];
            }
            array[top] = null;
            top--;
        }
    }
    
    public String get(int index) {
        if (index >= 0 && index <= top) {
            return array[index];
        }
        return null;
    }
    
    public String[] toArray() {
        String[] result = new String[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = array[i];
        }
        return result;
    }
}

// Custom Queue implementation using circular array
class VehicleQueue {
    private String[] array;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    
    public VehicleQueue(int capacity) {
        this.capacity = capacity;
        this.array = new String[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }
    
    public void offer(String vehicle) {
        if (size < capacity) {
            rear = (rear + 1) % capacity;
            array[rear] = vehicle;
            size++;
        }
    }
    
    public String poll() {
        if (size > 0) {
            String vehicle = array[front];
            array[front] = null;
            front = (front + 1) % capacity;
            size--;
            return vehicle;
        }
        return null;
    }
    
    public String peek() {
        if (size > 0) {
            return array[front];
        }
        return null;
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean contains(String vehicle) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            if (array[index].equals(vehicle)) {
                return true;
            }
        }
        return false;
    }
    
    public int indexOf(String vehicle) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            if (array[index].equals(vehicle)) {
                return i;
            }
        }
        return -1;
    }
    
    public String[] toArray() {
        String[] result = new String[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[(front + i) % capacity];
        }
        return result;
    }
}

// Custom HashMap implementation using separate chaining
class VehicleHashMap {
    private static class Entry {
        String key;
        int value;
        Entry next;
        
        Entry(String key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }
    
    private Entry[] buckets;
    private int size;
    private int capacity;
    private static final double LOAD_FACTOR = 0.75;
    
    public VehicleHashMap(int capacity) {
        this.capacity = capacity;
        this.buckets = new Entry[capacity];
        this.size = 0;
    }
    
    private int hash(String key) {
        int hashCode = key.hashCode();
        return Math.abs(hashCode) % capacity;
    }
    
    public void put(String key, int value) {
        if ((double) size / capacity > LOAD_FACTOR) {
            resize();
        }
        
        int index = hash(key);
        Entry current = buckets[index];
        
        // Check if key already exists
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        
        // Add new entry at head of list
        Entry newEntry = new Entry(key, value);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
        size++;
    }
    
    public int get(String key) {
        int index = hash(key);
        Entry current = buckets[index];
        
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return -1; // Not found
    }
    
    public boolean containsKey(String key) {
        return get(key) != -1;
    }
    
    public void remove(String key) {
        int index = hash(key);
        Entry current = buckets[index];
        Entry prev = null;
        
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public void clear() {
        for (int i = 0; i < capacity; i++) {
            buckets[i] = null;
        }
        size = 0;
    }
    
    private void resize() {
        int newCapacity = capacity * 2;
        Entry[] newBuckets = new Entry[newCapacity];
        
        for (int i = 0; i < capacity; i++) {
            Entry current = buckets[i];
            while (current != null) {
                Entry next = current.next;
                int newIndex = Math.abs(current.key.hashCode()) % newCapacity;
                current.next = newBuckets[newIndex];
                newBuckets[newIndex] = current;
                current = next;
            }
        }
        
        buckets = newBuckets;
        capacity = newCapacity;
    }
    
    public String[] keys() {
        String[] result = new String[size];
        int idx = 0;
        for (int i = 0; i < capacity; i++) {
            Entry current = buckets[i];
            while (current != null) {
                result[idx++] = current.key;
                current = current.next;
            }
        }
        return result;
    }
}

public class ParkingLotManager {
    private static final int CAPACITY = 3;
    private static final String FILE_NAME = "parking.txt";
    
    // Custom data structures
    private VehicleStack parkedVehicles;
    private VehicleQueue waitingQueue;
    private VehicleHashMap vehicleMap;
    
    public ParkingLotManager() {
        parkedVehicles = new VehicleStack(CAPACITY);
        waitingQueue = new VehicleQueue(10); // Waiting queue can hold more
        vehicleMap = new VehicleHashMap(16);
        loadFromFile();
    }
    
    // Load data from file at start
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            // First line: parked vehicles (comma-separated, bottom to top)
            line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                String[] parked = line.split(",");
                for (String vehicle : parked) {
                    parkedVehicles.push(vehicle.trim());
                }
            }
            
            // Second line: waiting queue (comma-separated, front to back)
            line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                String[] waiting = line.split(",");
                for (String vehicle : waiting) {
                    waitingQueue.offer(vehicle.trim());
                }
            }
            
            // Rebuild vehicleMap from current state
            rebuildVehicleMap();
            
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
    
    // Rebuild the HashMap from current parked vehicles
    private void rebuildVehicleMap() {
        vehicleMap.clear();
        int stackSize = parkedVehicles.size();
        for (int i = 0; i < stackSize; i++) {
            String vehicle = parkedVehicles.get(i);
            vehicleMap.put(vehicle, i + 1);
        }
    }
    
    // Save data to file on exit
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            // Write parked vehicles (bottom to top)
            if (!parkedVehicles.isEmpty()) {
                String[] parked = parkedVehicles.toArray();
                writer.write(String.join(",", parked));
            }
            writer.newLine();
            
            // Write waiting queue (front to back)
            if (!waitingQueue.isEmpty()) {
                String[] waiting = waitingQueue.toArray();
                writer.write(String.join(",", waiting));
            }
            writer.newLine();
            
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    // Park a vehicle
    public void parkVehicle(String vehicleNumber) {
        // Check for duplicate in parked vehicles
        if (vehicleMap.containsKey(vehicleNumber)) {
            System.out.println("Vehicle " + vehicleNumber + " is already parked.");
            return;
        }
        
        // Check if waiting queue has this vehicle
        if (waitingQueue.contains(vehicleNumber)) {
            System.out.println("Vehicle " + vehicleNumber + " is already in waiting queue.");
            return;
        }
        
        if (!parkedVehicles.isFull()) {
            // Park in stack
            parkedVehicles.push(vehicleNumber);
            int slot = parkedVehicles.size();
            vehicleMap.put(vehicleNumber, slot);
            System.out.println("Vehicle " + vehicleNumber + " parked. Slot: " + slot);
        } else {
            // Lot full, add to waiting queue
            waitingQueue.offer(vehicleNumber);
            int position = waitingQueue.size();
            System.out.println("Lot full. Vehicle added to waiting queue. Position: " + position);
        }
        saveToFile();
    }
    
    // Exit a vehicle
    public void exitVehicle(String vehicleNumber) {
        if (!vehicleMap.containsKey(vehicleNumber)) {
            System.out.println("Vehicle " + vehicleNumber + " not found.");
            return;
        }
        
        int slot = vehicleMap.get(vehicleNumber);
        int stackIndex = slot - 1; // Convert to 0-based index
        
        // Remove from stack at the specific index
        parkedVehicles.removeAt(stackIndex);
        
        vehicleMap.remove(vehicleNumber);
        System.out.println(vehicleNumber + " exited.");
        
        // Move next waiting vehicle to freed slot
        if (!waitingQueue.isEmpty()) {
            String nextVehicle = waitingQueue.poll();
            parkedVehicles.push(nextVehicle);
            int newSlot = parkedVehicles.size();
            vehicleMap.put(nextVehicle, newSlot);
            System.out.println(nextVehicle + " parked from queue. Slot: " + newSlot);
        }
        
        // Rebuild map to ensure correct slot numbers
        rebuildVehicleMap();
        saveToFile();
    }
    
    // Search for a vehicle
    public void searchVehicle(String vehicleNumber) {
        if (vehicleMap.containsKey(vehicleNumber)) {
            int slot = vehicleMap.get(vehicleNumber);
            System.out.println("Vehicle " + vehicleNumber + " found at Slot: " + slot);
        } else if (waitingQueue.contains(vehicleNumber)) {
            int position = waitingQueue.indexOf(vehicleNumber) + 1;
            System.out.println("Vehicle " + vehicleNumber + " is in waiting queue at Position: " + position);
        } else {
            System.out.println("Vehicle " + vehicleNumber + " not found.");
        }
    }
    
    // Display current state
    public void display() {
        System.out.println("--- Parking Lot Status ---");
        
        // Display slots 1 to CAPACITY
        int stackSize = parkedVehicles.size();
        for (int i = 1; i <= CAPACITY; i++) {
            if (i <= stackSize) {
                System.out.println("Slot " + i + ": " + parkedVehicles.get(i - 1));
            } else {
                System.out.println("Slot " + i + ": Empty");
            }
        }
        
        System.out.println("Waiting: " + waitingQueue.size());
        if (!waitingQueue.isEmpty()) {
            String[] waiting = waitingQueue.toArray();
            for (int i = 0; i < waiting.length; i++) {
                System.out.println("  Position " + (i + 1) + ": " + waiting[i]);
            }
        }
    }
    
    // Main menu
    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            System.out.println("\n=== Parking Lot Manager ===");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Display");
            System.out.println("5. Exit Program");
            System.out.print("Enter option: ");
            
            String input = scanner.nextLine().trim();
            
            switch (input) {
                case "1":
                    System.out.print("Enter vehicle number (e.g., CG04AB1234): ");
                    String parkVehicle = scanner.nextLine().trim().toUpperCase();
                    if (!parkVehicle.isEmpty()) {
                        parkVehicle(parkVehicle);
                    } else {
                        System.out.println("Invalid vehicle number.");
                    }
                    break;
                    
                case "2":
                    System.out.print("Enter vehicle number to exit: ");
                    String exitVehicle = scanner.nextLine().trim().toUpperCase();
                    if (!exitVehicle.isEmpty()) {
                        exitVehicle(exitVehicle);
                    } else {
                        System.out.println("Invalid vehicle number.");
                    }
                    break;
                    
                case "3":
                    System.out.print("Enter vehicle number to search: ");
                    String searchVehicle = scanner.nextLine().trim().toUpperCase();
                    if (!searchVehicle.isEmpty()) {
                        searchVehicle(searchVehicle);
                    } else {
                        System.out.println("Invalid vehicle number.");
                    }
                    break;
                    
                case "4":
                    display();
                    break;
                    
                case "5":
                    System.out.println("Saving data and exiting...");
                    saveToFile();
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        ParkingLotManager manager = new ParkingLotManager();
        manager.run();
    }
}