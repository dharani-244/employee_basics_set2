
    import java.sql.*;
import java.util.Scanner;

public class Main1{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String url="jdbc:mysql://localhost:3306/store_db";
        String username="root";
        String password="Admin@123";
    
        try{

        Connection con=DriverManager.getConnection(url,username,password);
        

        while(true) {

            System.out.println("\n1.Add Employee");
            System.out.println("2.View Employees");
            System.out.println("3.Update Employee");
            System.out.println("4.Delete Employee");
            System.out.println("5.Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Designation: ");
                    String des = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Salary: ");
                    double sal = sc.nextDouble();

        String sql =
        "insert into employees values(?,?,?,?,?)";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, des);
        ps.setString(4, dept);
        ps.setDouble(5, sal);


                    
                    break;

                case 2:
                     Statement st = con.createStatement();

        ResultSet rs =
        st.executeQuery("select * from employees");

        while(rs.next()) {
            System.out.println(
                rs.getInt("employee_id") + " " +
                rs.getString("employee_name") + " " +
                rs.getString("designation") + " " +
                rs.getString("department") + " " +
                rs.getDouble("salary")
            );
        }
                    
                    break;

                case 3:
                    System.out.print("Employee ID: ");
                    int uid = sc.nextInt();

                    System.out.print("New Salary: ");
                    double nsal = sc.nextDouble();
                     String sql1 =
                         "update employees set salary=? where employee_id=?";

                    PreparedStatement ps1 =
                                    con.prepareStatement(sql1);

        ps.setDouble(1, sal);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

                    
                    break;

                case 4:
                      String sql2 =
        "delete from employees where employee_id=?";
                    System.out.print("Employee ID: ");
                    int did = sc.nextInt();
                    PreparedStatement ps2 =
        con.prepareStatement(sql2);

        ps.setInt(1, did);

       

                   
                    break;

                case 5:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
            }catch(Exception e){
            System.out.println("error");
            }
        }
    }
}

