package com.eddie.house2.utils;

import org.apache.commons.beanutils.BeanUtils;

import java.util.Map;

/**
 * @author IAmDraon
 * @version 1.0
 * @time 23/05/15 18:33
 */
public class WebUtils {
    /**
     * 把map中的值注入到对应的javabean属性中
     * @param value
     * @param bean
     * @param <T>
     * @return
     */
    public static <T> T copyParamToBean(Map value, T bean){
        try {
            BeanUtils.populate(bean,value);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }

    /**
     * 将字符串转为int类型
     * @param strInt
     * @param defaultValue
     * @return
     */
    public static int parseInt(String strInt,int defaultValue){
        try {
            if (strInt==null){
                return defaultValue;
            }
            return Integer.parseInt(strInt);
        } catch (Exception e) {
            //e.printStackTrace();
        }
        return defaultValue;
    }
    /**
     * 将字符串转为double类型
     * @param strDouble
     * @param defaultValue
     * @return
     */
    public static double parseDouble(String strDouble,int defaultValue){
        try {
            if (strDouble==null){
                return defaultValue;
            }
            return Double.parseDouble(strDouble);
        } catch (Exception e) {
            //e.printStackTrace();
        }
        return defaultValue;
    }
}
