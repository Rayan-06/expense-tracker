import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] categories = new String[100];
        double[] amounts = new double[100];
        int count = 0;

        while (true) {
            System.out.println("\n1.Add 2.View 3.Total 4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Category: "); categories[count] = sc.nextLine();
                System.out.print("Amount: "); amounts[count] = sc.nextDouble(); sc.nextLine();
                count++;
            } 
            else if (choice == 2) {
                for (int i=0; i<count; i++)
                    System.out.println(categories[i] + " - $" + amounts[i]);
            } 
            else if (choice == 3) {
                double total=0; for (int i=0;i<count;i++) total+=amounts[i];
                System.out.println("Total: $" + total);
            } 
            else break;
        }
        System.out.println("Goodbye!");
    }
}
