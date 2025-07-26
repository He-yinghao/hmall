import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

//@SpringBootTest
public class DataBaseConectTest {
    @Test
    public void test() {
//        使用jdbc连接数据库mysql
        // 数据库连接信息
        String url = "jdbc:mysql://192.168.180.130:3306/hmall"; // 数据库URL
        String username = "root"; // 数据库用户名
        String password = "123"; // 数据库密码

        // JDBC 连接对象
        Connection connection = null;
        // SQL 语句执行对象
        Statement statement = null;
        // 结果集对象
        ResultSet resultSet = null;

        try {
            // 1. 加载 MySQL JDBC 驱动
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 建立数据库连接
            connection = DriverManager.getConnection(url, username, password);

            // 3. 创建 Statement 对象
            statement = connection.createStatement();

            // 4. 执行 SQL 查询
            String sql = "SELECT * FROM user"; // 查询 user 表的所有数据
            resultSet = statement.executeQuery(sql);

            // 5. 遍历结果集并输出数据
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String usernameFromDB = resultSet.getString("username");
                String phone = resultSet.getString("phone");

                System.out.println("ID: " + id + ", Username: " + usernameFromDB + ", phone: " + phone);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 6. 关闭资源
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}


