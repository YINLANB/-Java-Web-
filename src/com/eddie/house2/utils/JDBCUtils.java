package com.eddie.house2.utils;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * @author Eddie
 * @datetime 23/10/28 9:37
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：工具类，提取出共有的获取连接、关闭资源的代码
 */
@SuppressWarnings({"all"})//这句话的本质作用的右上角的关闭警告级别一样
public class JDBCUtils {
    ///**
    // * 没有使用连接池的版本一
    // */
    //private static String driver;
    //private static String url;
    //private static String user;
    //private static String pwd;
    //
    ///**
    // * static代码块可以使得在类第一次初始化的时候就进行读取连接参数（只读取一次），防止在getConnection方法需要多次读取文件的情况
    // */
    //static {
    //    try {
    //        Properties properties = new Properties();
    //        properties.load(new FileInputStream("src\\druid.properties"));
    //        driver = properties.getProperty("driver");
    //        url = properties.getProperty("url");
    //        user = properties.getProperty("user");
    //        pwd = properties.getProperty("pwd");
    //        Class.forName(driver);
    //    } catch (Exception e) {
    //        //是因为这样可以将编译异常转换为运行时异常，让调用者有两种选择，一是打印出来；二是调用者也可以继续往上抛出异常
    //        e.printStackTrace();
    //        throw new RuntimeException(e);
    //    }
    //}
    //
    //public static Connection getConnection() {
    //    try {
    //        return DriverManager.getConnection(url, user, pwd);
    //    } catch (SQLException e) {
    //        e.printStackTrace();
    //        throw new RuntimeException(e);
    //    }
    //}

    /**
     * 使用了druid连接池的【最佳版本】
     */
    private static DataSource dataSource;

    /**
     * static代码块可以使得在类第一次初始化的时候就进行读取连接参数（只读取一次），防止在getConnection方法需要多次读取文件的情况
     */
    static {
        try {
            Properties properties = new Properties();
            //properties.load(new FileInputStream("src\\druid.properties"));
            properties.load(JDBCUtils.class.getClassLoader().getResourceAsStream("druid.properties"));
            //这种软连接通过工厂类获取连接池的本质 其实也是在内部进行创建对象并读取配置文件固定key的信息
            //和硬编码类似，只不过是别人工厂类内部帮你做了这些工作
            dataSource = DruidDataSourceFactory.createDataSource(properties);
        } catch (Exception e) {
            //是因为这样可以将编译异常转换为运行时异常，让调用者有两种选择，一是打印出来；二是调用者也可以继续往上抛出异常
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() {
        try {
            return dataSource.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //如果用了连接池技术，那么connection.close()方法只是取消连接的引用，连接本身还在连接池中
    public static void close(ResultSet resultSet, Statement statement, Connection connection) {
        try {
            if (resultSet != null) {
                resultSet.close();
            }
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    //以下是测试工具类的有效性

    ///**
    // * 测试使用工具类进行dml
    // */
    //@Test
    //public void testJDBCUtilsDML() {
    //    //自动化测试框架不能从控制台输入数据
    //    //Scanner scanner = new Scanner(System.in);
    //    //System.out.print("please input new name:");
    //    //String name = scanner.nextLine();
    //    //System.out.print("please input id:");
    //    //int id = scanner.nextInt();
    //
    //    String name = "王晶";
    //    int id = 3;
    //    Connection connection = null;
    //    PreparedStatement preparedStatement = null;
    //    try {
    //        connection = JDBCUtils.getConnection();
    //
    //        //String sql1 = "update actor set name=? where id=?";
    //        //preparedStatement = connection.prepareStatement(sql1);
    //        //preparedStatement.setString(1, name);
    //        //preparedStatement.setInt(2, id);
    //
    //        String sql2 = "delete from actor where id > ?";
    //        preparedStatement = connection.prepareStatement(sql2);
    //        preparedStatement.setInt(1, 50);
    //        int rows = preparedStatement.executeUpdate();
    //        System.out.println(rows > 0 ? "success" : "failure");
    //    } catch (SQLException e) {
    //        e.printStackTrace();
    //        throw new RuntimeException(e);
    //    } finally {
    //        JDBCUtils.close(null, preparedStatement, connection);
    //    }
    //}
    //
    ///**
    // * 测试使用工具类进行查询操作
    // */
    //@Test
    //public void testJDBCUtilsQuery() {
    //    Connection connection = null;
    //    PreparedStatement preparedStatement = null;
    //    ResultSet resultSet = null;
    //    try {
    //        connection = JDBCUtils.getConnection();
    //        //得到接口运行时的真实类型，也就是看看动态绑定到哪个类型了，定位源码/了解底层非常有用
    //        System.out.println(connection.getClass());
    //        String sql = "select * from actor";
    //        preparedStatement = connection.prepareStatement(sql);
    //        resultSet = preparedStatement.executeQuery();
    //        while (resultSet.next()) {
    //            int id = resultSet.getInt("id");
    //            String name = resultSet.getString("name");
    //            String sex = resultSet.getString("sex");
    //            String borndate = EddieUtils.datetime2String(resultSet.getTimestamp("borndate"));
    //            String phone = resultSet.getString("phone");
    //            System.out.println(id + "\t" + name + "\t" + sex + "\t" + borndate + "\t" + phone);
    //        }
    //    } catch (SQLException e) {
    //        e.printStackTrace();
    //        throw new RuntimeException(e);
    //    } finally {
    //        JDBCUtils.close(resultSet, preparedStatement, connection);
    //    }
    //}
}
