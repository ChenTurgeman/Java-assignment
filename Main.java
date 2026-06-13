// Part 5: Execution (Main)

public class Main {
    public static void main(String[] args) {
        DatacenterConfig.printSop();

        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("DB-01", 500);

        node1.togglePower();
        node2.togglePower();

        node1.allocateMemory(32);
        node2.allocateMemory(32);

        System.out.println("Compute Node Report: " + node1.generateHealthReport());
        System.out.println("Database Node Report: " + node2.generateHealthReport());  
    }
}