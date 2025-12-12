import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class UserModel {

    public boolean addUser(User user) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return false;

            String sql = "INSERT INTO users(name, phone, emergency_contact, place) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getPhone());
            ps.setString(3, user.getEmergencyContact());
            ps.setString(4, user.getPlace());

            int row = ps.executeUpdate();
            return row > 0;

        } catch (Exception e) {
            System.out.println("Error adding user: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<User> getAllUsers() {
        ArrayList<User> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return list;

            String sql = "SELECT * FROM users";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setName(rs.getString("name"));
                u.setPhone(rs.getString("phone"));
                u.setEmergencyContact(rs.getString("emergency_contact"));
                u.setPlace(rs.getString("place"));
                list.add(u);
            }
        } catch (Exception e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
        return list;
    }

    public boolean isPlaceSafe(String place) {
        String[] unsafePlaces = {"dark alley", "abandoned building", "isolated park"};
        for (String unsafe : unsafePlaces) {
            if (place.equalsIgnoreCase(unsafe)) return false;
        }
        return true;
    }
}
