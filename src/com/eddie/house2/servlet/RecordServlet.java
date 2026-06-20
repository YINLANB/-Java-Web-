package com.eddie.house2.servlet; /**
 * @author Eddie
 * @datetime 23/12/27 22:04
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */

import com.eddie.house2.bean.MyTime;
import com.eddie.house2.bean.Record;
import com.eddie.house2.service.RecordService;
import com.eddie.house2.service.RecordServiceImpl;
import com.eddie.house2.utils.WebUtils;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "RecordServlet", value = "/RecordServlet")
public class RecordServlet extends BaseServlet {
    private RecordService recordService = new RecordServiceImpl();

    protected void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int readYear = WebUtils.parseInt(request.getParameter("readYear"), -1);
        int readMonth = WebUtils.parseInt(request.getParameter("readMonth"), -1);
        MyTime myTime = new MyTime(readYear, readMonth);
        List<Record> list = null;
        try {
            list = recordService.list(myTime);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "该月数据不存在！请重新选择另一个月份查询数据！");
            request.getRequestDispatcher("/pages/message.jsp").forward(request, response);
        }
        request.setAttribute("list", list);
        request.setAttribute("time", myTime);
        request.getRequestDispatcher("/pages/show.jsp").forward(request, response);
    }

    protected void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = WebUtils.parseInt(request.getParameter("id"), -1);
        int readYear = WebUtils.parseInt(request.getParameter("readYear"), -1);
        int readMonth = WebUtils.parseInt(request.getParameter("readMonth"), -1);
        MyTime myTime = new MyTime(readYear, readMonth);
        recordService.delete(id, myTime);
        request.setAttribute("msg", "删除成功");
        request.getRequestDispatcher("/pages/message.jsp").forward(request, response);

    }

    protected void add(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ArrayList<Record> list = new ArrayList<>();
        for (int i = 1; i <= 6; i++) {
            double rent = WebUtils.parseDouble(request.getParameter("rent" + i), -1);
            double waterFee = WebUtils.parseDouble(request.getParameter("waterFee" + i), -1);
            double powerFee = WebUtils.parseDouble(request.getParameter("powerFee" + i), -1);
            Record record = new Record(null, rent, waterFee, powerFee);
            list.add(record);
        }
        int addYear = WebUtils.parseInt(request.getParameter("addYear"), -1);
        int addMonth = WebUtils.parseInt(request.getParameter("addMonth"), -1);
        recordService.add(new MyTime(addYear, addMonth), list);
        request.setAttribute("msg", "登记水电表信息添加成功!");
        request.getRequestDispatcher("/pages/message.jsp").forward(request, response);
    }

    protected void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Record record = WebUtils.copyParamToBean(request.getParameterMap(), new Record());
        int readYear = WebUtils.parseInt(request.getParameter("readYear"), -1);
        int readMonth = WebUtils.parseInt(request.getParameter("readMonth"), -1);
        MyTime myTime = new MyTime(readYear, readMonth);
        recordService.update(record, myTime);
        request.setAttribute("msg","更新成功");
        request.getRequestDispatcher("/pages/message.jsp").forward(request, response);
    }
    protected void queryById(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = WebUtils.parseInt(request.getParameter("id"), -1);
        int readYear = WebUtils.parseInt(request.getParameter("readYear"), -1);
        int readMonth = WebUtils.parseInt(request.getParameter("readMonth"), -1);
        MyTime myTime = new MyTime(readYear, readMonth);
        Record record=recordService.queryById(id, myTime);
        request.setAttribute("record",record);
        request.setAttribute("time",myTime);
        request.getRequestDispatcher("/pages/update.jsp").forward(request, response);
    }

}
