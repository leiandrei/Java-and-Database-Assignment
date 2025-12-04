import java.util.*;
import java.sql.*;

public class DataEntry {    

    static final String URL = "jdbc:mariadb://localhost:3306/dbtest";
    static final String USER = "root";
    static final String PASS = "admin";

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int choice;

        try(Connection dbConnection = DriverManager.getConnection(URL, USER, PASS)) {

            do {
                System.out.println("\n=== DATA ENTRY MENU ===");
                menu();
                choice = scan.nextInt();
                scan.nextLine();

                switch(choice) 
                {
                    case 1: 
                        funcInsertClassification(dbConnection, scan);
                        break;
                    case 2: 
                        funcInsertName(dbConnection, scan);
                        break;
                    case 3: 
                        funcViewTblName(dbConnection);
                        break;
                    case 4:
                        System.out.println("Exiting the program.");
                        break;
                    default:
                        break;
                }
                
            } while (choice != 4);



        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
            
        scan.close();
    }

    public static void menu() 
    {
        System.out.println("1. Insert Data in tblClassification");
        System.out.println("2. Insert Data in tblName");
        System.out.println("3. View tblName Records");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void funcInsertClassification(Connection dbConnection, Scanner scan) 
    {
        System.out.println("\n=== tblClassfication Entry ====");
        String dbInsertSql = "INSERT INTO tblClassification (strClasCode, strClasName, strClasNotes) VALUES (?, ?, ?)";

        try (PreparedStatement objPstmt = dbConnection.prepareStatement(dbInsertSql)) {

            while(true)
            {
                System.out.print("Enter Classification Code: ");
                String strClassCode = scan.nextLine();

                if (strClassCode.equals("-1")) {
                    break;
                }

                System.out.print("Enter Classification Name: ");
                String strClassName = scan.nextLine();

                System.out.print("Enter Classification Notes: ");
                String strClassNotes = scan.nextLine();

                objPstmt.setString(1, strClassCode);
                objPstmt.setString(2, strClassName);
                objPstmt.setString(3, strClassNotes);

                objPstmt.executeUpdate();
                System.out.println("Record inserted successfully!\n");
            }


        } catch (SQLException e) {
            System.out.println("Error inserting record: " + e.getMessage());
        }

    }

    public static void funcInsertName(Connection dbConnection, Scanner scan)
    {
        System.out.println("\n=== tblName Entry ====");
        String dbInsertSql = "INSERT INTO tblName (strNameCode, strNameLast, strNameFirst, strNameMiddle, strNameNotes) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement objPstmt = dbConnection.prepareStatement(dbInsertSql)) {

            while(true)
            {
                System.out.println("Enter Name Code: ");
                String strNameCode = scan.nextLine();

                if (strNameCode.equals("-1")) {
                    break;
                }

                System.out.println("Enter Last Name: ");
                String strNameLast = scan.nextLine();

                System.out.println("Enter First Name: ");
                String strNameFirst = scan.nextLine();

                System.out.println("Enter Middle Name: ");
                String strNameMiddle = scan.nextLine();

                System.out.println("Enter Name Notes: ");
                String strNameNotes = scan.nextLine();

                objPstmt.setString(1, strNameCode);
                objPstmt.setString(2, strNameLast);        
                objPstmt.setString(3, strNameFirst);
                objPstmt.setString(4, strNameMiddle);
                objPstmt.setString(5, strNameNotes);

                objPstmt.executeUpdate();
                System.out.println("Record inserted successfully!\n");

            }

        } catch (SQLException e) {
            System.out.println("Error inserting record: " + e.getMessage());
        }
    }

    public static void funcViewTblName(Connection dbConnection)
    {
        System.out.println("\n=== View tblName Records ===");
        String dbQuery = "SELECT strNameCode, strNameLast, strNameFirst, strNameMiddle, strNameNotes FROM tblName";

        try (Statement objStmt = dbConnection.createStatement();
             ResultSet objRs = objStmt.executeQuery(dbQuery)) {

            while (objRs.next()) {
                String strNameCode = objRs.getString("strNameCode");
                String strNameLast = objRs.getString("strNameLast");
                String strNameFirst = objRs.getString("strNameFirst");
                String strNameMiddle = objRs.getString("strNameMiddle");
                String strNameNotes = objRs.getString("strNameNotes");

                System.out.println(strNameCode + ": " + strNameLast + ", " + strNameFirst + " " + strNameMiddle + " - " + strNameNotes); 
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving records: " + e.getMessage());
        }


    }
}
