import java.util.Scanner;

public class UserView {
    private Scanner sc = new Scanner(System.in);

    public User getUserInput() {
        User u = new User();
        System.out.print("Enter Name: ");
        u.setName(sc.nextLine());
        System.out.print("Enter Phone: ");
        u.setPhone(sc.nextLine());
        System.out.print("Enter Emergency Contact: ");
        u.setEmergencyContact(sc.nextLine());
        System.out.print("Enter Place: ");
        u.setPlace(sc.nextLine());
        return u;
    }

    public void displayUser(User u) {
        System.out.println("Name: " + u.getName());
        System.out.println("Phone: " + u.getPhone());
        System.out.println("Emergency Contact: " + u.getEmergencyContact());
        System.out.println("Place: " + u.getPlace());
        System.out.println("---------------------------");
    }
}
