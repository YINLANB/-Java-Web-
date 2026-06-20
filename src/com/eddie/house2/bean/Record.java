package com.eddie.house2.bean;

/**
 * @author Eddie
 * @datetime 23/12/27 11:33
 * @我的B站账号 Eddie同学
 * @我的微信 【eddievv95】
 * <p>
 * ================================================================================
 * !!!凡是有关Java的作业、课程/毕业设计、实验报告、进编程群...都可以加我微信【eddievv95】哦!!!
 * ================================================================================
 * <p>
 * 此类作用：
 */
public class Record {
    private Integer id;
    private Double rent;
    private Double waterFee;
    private Double powerFee;

    public Record() {
    }

    public Record(Integer id, Double rent, Double waterFee, Double powerFee) {
        this.id = id;
        this.rent = rent;
        this.waterFee = waterFee;
        this.powerFee = powerFee;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public Double getRent() {
        return rent;
    }

    public void setRent(Double rent) {
        this.rent = rent;
    }

    public Double getWaterFee() {
        return waterFee;
    }

    public void setWaterFee(Double waterFee) {
        this.waterFee = waterFee;
    }

    public Double getPowerFee() {
        return powerFee;
    }

    public void setPowerFee(Double powerFee) {
        this.powerFee = powerFee;
    }

    @Override
    public String toString() {
        return "Record{" +
                "id=" + id +
                ", rent=" + rent +
                ", waterFee=" + waterFee +
                ", powerFee=" + powerFee +
                '}';
    }
}
