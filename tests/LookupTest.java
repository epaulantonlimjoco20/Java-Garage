package project;
import java.sql.*;
public class LookupTest {
 public static void main(String[] args) throws Exception {
  try (Connection c = DriverManager.getConnection("jdbc:h2:mem:garage;MODE=MSSQLServer"); Statement st=c.createStatement()) {
   st.execute("CREATE TABLE Tbl_Customers (CustomerID INT PRIMARY KEY, Email VARCHAR(255))");
   st.execute("INSERT INTO Tbl_Customers VALUES (7,'demo@example.invalid')");
   DatabaseConnection db=new DatabaseConnection(){
    public Connection getConnection() throws SQLException {return DriverManager.getConnection("jdbc:h2:mem:garage;MODE=MSSQLServer");}
   };
   if(!db.checkCustomer(7,"demo@example.invalid") || db.checkCustomer(8,"demo@example.invalid") || db.checkCustomer(7,"other@example.invalid"))throw new AssertionError();
   System.out.println("Three customer lookup checks passed.");
  }
 }
}
