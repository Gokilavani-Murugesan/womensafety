import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserModel model = new UserModel();
        UserView view = new UserView();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Women Travel Safety System ---");
            System.out.println("1. Check Location Safety");
            System.out.println("2. Travel Safety Tips");
            System.out.println("3. Need Help / Emergency");
            System.out.println("4. Add Your Details");
            System.out.println("5. View All Users");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter the location to check: ");
                    String place = sc.nextLine();
                    if (model.isPlaceSafe(place)) {
                        System.out.println("✅ " + place + " is safe.");
                    } else {
                        System.out.println("⚠️ " + place + " may not be safe!");
                    }
                }
                case 2 -> {
                    System.out.println("\n--- Travel Safety Tips ---");
                    System.out.println("• Avoid isolated places at night.");
                    System.out.println("• Always inform someone of your whereabouts.");
                    System.out.println("• Keep your phone charged and handy.");
                    System.out.println("• Travel in groups if possible.");
                    System.out.println("• Trust your instincts.");
                }
                case 3 -> {
                    System.out.println("\n--- Emergency Help ---");
                    System.out.println("• Call your emergency contact immediately.");
                    System.out.println("• Dial local emergency services (e.g., 100 in India).");
                    System.out.println("• Stay in a safe public place until help arrives.");
                }
                case 4 -> {
                    User u = view.getUserInput();
                    if (model.addUser(u)) {
                        System.out.println("User added successfully!");
                    } else {
                        System.out.println("Failed to add user.");
                    }
                }
                case 5 -> {
                    ArrayList<User> users = model.getAllUsers();
                    for (User u : users) view.displayUser(u);
                }
                case 6 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
