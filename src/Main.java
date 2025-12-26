import java.sql.*;

public class Main {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/mydb";
    private static final String username = "root";
    private static final String password = "root";
    public static void main(String[] args) {

//        1. Loading the Class-Driver
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.getMessage();
        }

//        2. Create connection
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

//        3. Create the Query
//            String query = "SELECT * FROM student";

//            Inserting the data
            /*String query =
                    String.format("INSERT INTO student(sid, sname, course, phone) VALUES(%o, '%s', '%s', %d)", 1002, "Aquib", "CSE", 789332744);*/

//            Updating the data
            /*String query = String.format("UPDATE student SET sid=%o WHERE phone=%d",2, 789332744);*/

//            Deleting the data
            String query = "DELETE FROM student WHERE sid=1";

//        4. Execute the query to fetch the data
//            ResultSet resultSet = statement.executeQuery(query);
            /*while(resultSet.next()){
                int sid = resultSet.getInt("sid");
                String sname = resultSet.getString("sname");
                String course = resultSet.getString("course");
                int phone = resultSet.getInt("phone");

                System.out.println("Student-ID: "+sid);
                System.out.println("Student-Name: "+sname);
                System.out.println("Course: "+course);
                System.out.println("Phone: "+phone);
            }*/
            int rowsAffected = statement.executeUpdate(query);
            if(rowsAffected > 0){
                System.out.println(rowsAffected+" record affected");
            }else{
                System.out.println("No records affected");
            }
        }catch(SQLException se){
            se.getMessage();
        }
    }
}
