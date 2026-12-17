import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            Connection conn = Students.pripojSe();
            System.out.println("Pripojeno k databázi.");

            Students.vytvorTabulkuStudents(conn);
            Students.nactiCsvAVloz(conn, "data/students.csv");

            System.out.println("Data uložena.");

            Students.zobrazVekMeziSestnactAzOsmnact(conn);
        } catch (SQLException e) {
            System.out.println("Chyba s databází: " + e.getMessage());
        }
    }
}