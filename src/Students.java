import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

public class Students {
    private static final String URL = "jdbc:mysql://localhost:3306/skola";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection pripojSe() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void vytvorTabulkuStudents(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS Students (id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(50) NOT NULL, age INT NOT NULL, class VARCHAR(10) NOT NULL)";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static void nactiCsvAVloz(Connection conn, String cesta) throws SQLException {
        String sql = "INSERT INTO Students(name, age, class) VALUES (?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        try {
            BufferedReader br = new BufferedReader(new FileReader(cesta));
            String radek;
            boolean prvniRadek = true;

            while ((radek = br.readLine()) != null) {
                if (prvniRadek) {
                    prvniRadek = false;
                    continue;
                }

                String[] data = radek.split(",");
                if (data.length == 3) {
                    pstmt.setString(1, data[0].trim());
                    pstmt.setInt(2, Integer.parseInt(data[1].trim()));
                    pstmt.setString(3, data[2].trim());
                    pstmt.executeUpdate();
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Chyba při čtení souboru: " + e.getMessage());
        }

        pstmt.close();
    }

    public static void zobrazVekMeziSestnactAzOsmnact(Connection conn) throws SQLException {
        String sql = "SELECT name, age, class FROM Students WHERE age BETWEEN 16 AND 18";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String className = rs.getString("class");
                System.out.println(name + " " + age + " " + className);
            }
        }
    }
}