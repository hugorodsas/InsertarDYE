import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:xe";
        String user="RIBERA";
        String password="ribera";

        try (Connection conn = DriverManager.getConnection(url,user,password);
             Statement statement = conn.createStatement()){
            String insertDept = "INSERT INTO DEPARTAMENTO3 (id,nombre) VALUES (?,?)";
            try (PreparedStatement preparedStatement = conn.prepareStatement(insertDept)){
                preparedStatement.setInt(1,1);
                preparedStatement.setString(2,"Recursos Humanos");
                preparedStatement.executeUpdate();

                preparedStatement.setInt(1,2);
                preparedStatement.setString(2,"Desarrollo");
                preparedStatement.executeUpdate();

                preparedStatement.setInt(1,3);
                preparedStatement.setString(2,"Informatico");
                preparedStatement.executeUpdate();
            }
            String emp = "INSERT INTO EMPLEADO3 (id, nombre, salario, departamento_id) VALUES (?,?,?,?)";
            try (PreparedStatement preparedStatement = conn.prepareStatement(emp)){
                preparedStatement.setInt(1,1);
                preparedStatement.setString(2,"Ana");
                preparedStatement.setDouble(3,4000);
                preparedStatement.setInt(4,2);
                preparedStatement.executeUpdate();

                preparedStatement.setInt(1,2);
                preparedStatement.setString(2,"Juan");
                preparedStatement.setDouble(3,50000);
                preparedStatement.setInt(4,1);
                preparedStatement.executeUpdate();

                preparedStatement.setInt(1,3);
                preparedStatement.setString(2,"Luis");
                preparedStatement.setDouble(3,6000);
                preparedStatement.setInt(4,3);
                preparedStatement.executeUpdate();
            }

        }catch (SQLException e){
            System.out.println("ERROR: "+e.getMessage());
        }
    }
}
