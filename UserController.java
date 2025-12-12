import java.util.ArrayList;

public class UserController {
    private ArrayList<User> users = new ArrayList<>();

    public void add(User u) {
        users.add(u);
    }

    public ArrayList<User> getAll() {
        return users;
    }
}
