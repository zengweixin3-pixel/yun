package com.yupi.yupicturebacked.utils;

import java.awt.*;

public class ColorTransformUtils {

    public ColorTransformUtils() {
        // 工具类不需要实例化
    }

    /**
     * 获取标准颜色值,将数据万象的五位数值转化成六位
     *
     * @param color 颜色值（0-255）
     * @return 标准颜色值（0-1）
     */
    public static String getStandardColor(String color) {
        if (color != null && color.length() == 7) {
            return color.substring(0, 4) + "0" + color.substring(4, 7);
        }
        return color;
    }
}
