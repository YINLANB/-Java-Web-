package com.eddie.house2.dao;

import com.eddie.house2.bean.MyTime;
import com.eddie.house2.bean.Record;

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
public interface RecordDao {
    public List<Record> list(MyTime time);

    void delete(int id, MyTime myTime);

    void update(Record record, MyTime myTime);

    Record queryById(int id, MyTime myTime);

    void createTable(MyTime time);

    void insertRecord(MyTime time, ArrayList<Record> list);
}
