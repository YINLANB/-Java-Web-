package com.eddie.house2.service;

import com.eddie.house2.bean.MyTime;
import com.eddie.house2.bean.Record;
import com.eddie.house2.dao.RecordDao;
import com.eddie.house2.dao.impl.RecordDaoImpl;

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
public class RecordServiceImpl implements RecordService {
    private RecordDao recordDao=new RecordDaoImpl();
    @Override
    public List<Record> list(MyTime time) {
        return recordDao.list(time);
    }

    @Override
    public void delete(int id, MyTime myTime) {
        recordDao.delete(id,myTime);
    }

    @Override
    public void update(Record record, MyTime myTime) {
        recordDao.update(record,myTime);
    }

    @Override
    public Record queryById(int id, MyTime myTime) {
        return recordDao.queryById(id,myTime);
    }

    @Override
    public void add(MyTime time, ArrayList<Record> list) {
        recordDao.createTable(time);
        recordDao.insertRecord(time,list);
    }
}
