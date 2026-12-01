import java.sql.*;

public class TestJDBC {

    static final String URL  = "jdbc:postgresql://localhost:5432/isimm_lab2";
    static final String USER = "postgres";
    static final String PASS = "password";   

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connection established.");

            // Display all students (Statement)
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            System.out.println("--- All students ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name")
                        + " | " + rs.getString("section") + " | " + rs.getDouble("grade"));
            }
            rs.close();

            // Section GL only (PreparedStatement)
            ps = con.prepareStatement("SELECT * FROM students WHERE section = ?");
            ps.setString(1, "GL");
            rs = ps.executeQuery();
            System.out.println("--- Section GL ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name")
                        + " | " + rs.getDouble("grade"));
            }
            rs.close();
            ps.close();

            // INSERT
            ps = con.prepareStatement("INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
            ps.setString(1, "Nour");
            ps.setString(2, "GL");
            ps.setDouble(3, 13.5);
            System.out.println("INSERT -> rows affected: " + ps.executeUpdate());
            ps.close();

            // UPDATE
            ps = con.prepareStatement("UPDATE students SET grade = ? WHERE name = ?");
            ps.setDouble(1, 16.0);
            ps.setString(2, "Sarra");
            System.out.println("UPDATE -> rows affected: " + ps.executeUpdate());
            ps.close();

            // DELETE
            ps = con.prepareStatement("DELETE FROM students WHERE name = ?");
            ps.setString(1, "Nour");
            System.out.println("DELETE -> rows affected: " + ps.executeUpdate());
            ps.close();

        } catch (ClassNotFoundException e) {
            System.err.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("SQL error: " + e.getMessage());
        } finally {
            try { if (rs  != null) rs.close();  } catch (SQLException e) { e.printStackTrace(); }
            try { if (st  != null) st.close();  } catch (SQLException e) { e.printStackTrace(); }
            try { if (ps  != null) ps.close();  } catch (SQLException e) { e.printStackTrace(); }
            try { if (con != null) con.close(); } catch (SQLException e) { e.printStackTrace(); }
            System.out.println("Resources closed.");
        }
    }
}