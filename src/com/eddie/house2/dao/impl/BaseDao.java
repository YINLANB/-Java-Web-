package com.eddie.house2.dao.impl;

import com.eddie.house2.utils.JDBCUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Eddie
 * @datetime 23/11/03 9:36
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：构建一个通用dao
 */
//abstract抽象类不能实例化
public abstract class BaseDao<T> {
    //final的好处是不会被覆盖重写
    private final QueryRunner queryRunner = new QueryRunner();
    private Connection connection = null;

    /**
     * 执行insert、update、delete方法
     *
     * @param sql   要执行的sql语句
     * @param param 占位符参数
     * @return
     */
    public int dml(String sql, Object... param) {
        connection = JDBCUtils.getConnection();
        try {
            return queryRunner.update(connection, sql, param);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(null, null, connection);
        }
    }

    /**
     * 查询多条语句的情况
     *
     * @param sql
     * @param clazz
     * @param param
     * @return
     */
    public List<T> queryMulti(String sql, Class<T> clazz, Object... param) {
        connection = JDBCUtils.getConnection();
        try {
            return queryRunner.query(connection, sql, new BeanListHandler<T>(clazz), param);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(null, null, connection);
        }
    }

    /**
     * 查询单条记录的情况
     *
     * @param sql
     * @param clazz
     * @param param
     * @return
     */
    public T querySingle(String sql, Class<T> clazz, Object... param) {
        connection = JDBCUtils.getConnection();
        try {
            return queryRunner.query(connection, sql, new BeanHandler<T>(clazz), param);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(null, null, connection);
        }
    }

    /**
     * 查询单行单列的情况
     *
     * @param sql
     * @param param
     * @return
     */
    public Object queryScalar(String sql, Object... param) {
        connection = JDBCUtils.getConnection();
        try {
            return queryRunner.query(connection, sql, new ScalarHandler(), param);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.close(null, null, connection);
        }
    }
}
