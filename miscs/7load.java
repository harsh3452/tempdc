package miscs;
import java.util.Scanner;
class classLoad {
    static void printLoad(int servers, int processes) {
        if (servers <= 0) {
            System.out.println("No servers available.");
            return;
        }

        int each = processes / servers;
        int extra = processes % servers;
        for (int i = 0; i < servers; i++) {
            int total;
            if (extra-- > 0)
                total = each + 1;
            else
                total = each;
            System.out.println("Server " + (char) ('A' + i) +
                    " has " + total + " Processes");
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number of servers and processes:");
            int servers = sc.nextInt();
            int processes = sc.nextInt();
            while (true) {
                printLoad(servers, processes);
                System.out.println("\n1. Add Servers");
                System.out.println("2. Remove Servers");
                System.out.println("3. Add Processes");
                System.out.println("4. Remove Processes");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                switch (sc.nextInt()) {
                    case 1:
                        System.out.print("How many more servers?: ");
                        servers += sc.nextInt();
                        break;
                    case 2:
                        System.out.print("How many servers to remove?: ");
                        servers -= sc.nextInt();
                        if (servers < 0) servers = 0;
                        break;
                    case 3:
                        System.out.print("How many more processes?: ");
                        processes += sc.nextInt();
                        break;
                    case 4:
                        System.out.print("How many processes to remove?: ");
                        processes -= sc.nextInt();
                        if (processes < 0) processes = 0;
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}
