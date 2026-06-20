package com.eddie.house2.dao.impl;

import com.eddie.house2.bean.MyTime;
import com.eddie.house2.bean.Record;
import com.eddie.house2.dao.RecordDao;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Eddie
 * @datetime 23/12/27 22:08
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */
public class RecordDaoImpl extends BaseDao<Record> implements RecordDao {
    @Override
    public List<Record> list(MyTime time) {
        String sql = "select * from " + time.getYear() + "_" + time.getMonth();
        return queryMulti(sql, Record.class);
    }

    @Override
    public void delete(int id, MyTime myTime) {
        String sql = "delete from " + myTime.getYear() + "_" + myTime.getMonth() + " where id=?";
        dml(sql, id);
    }

    @Override
    public void update(Record record, MyTime myTime) {
        String sql = "update " + myTime.getYear() + "_" + myTime.getMonth() + " set rent=?,waterFee=?,powerFee=? where id=?";
        dml(sql, record.getRent(), record.getWaterFee(), record.getPowerFee(), record.getId());
    }

    @Override
    public Record queryById(int id, MyTime myTime) {
        String sql = "select * from " + myTime.getYear() + "_" + myTime.getMonth() + " where id=?";
        return querySingle(sql, Record.class, id);
    }

    @Override
    public void createTable(MyTime time) {
        String sql = "CREATE TABLE " + time.getYear() + "_" + time.getMonth() + " (\n" +
                "id INT PRIMARY KEY AUTO_INCREMENT,\n" +
                "rent INT NOT NULL,\n" +
                "waterFee DOUBLE NOT NULL,\n" +
                "powerFee DOUBLE NOT NULL)";
        dml(sql);
    }

    @Override
    public void insertRecord(MyTime time, ArrayList<Record> list) {
        for (Record record : list) {
            String sql = "insert into " + time.getYear() + "_" + time.getMonth() + " values(null,?,?,?)";
            dml(sql, record.getRent(),record.getWaterFee(),record.getPowerFee());
        }
    }
}
