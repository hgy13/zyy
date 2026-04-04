package com.hpzyy.jx.common.utils;

import lombok.extern.slf4j.Slf4j;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Excel工具类 - 简化版
 * <p>
 * 提供Excel相关的工具方法
 * </p>
 */
@Slf4j
public class ExcelUtils {

    /**
     * 检查文件是否为Excel格式
     *
     * @param fileName 文件名
     * @return 是否为Excel文件
     */
    public static boolean isExcelFile(String fileName) {
        if (fileName == null) {
            return false;
        }

        String lowerFileName = fileName.toLowerCase();
        return lowerFileName.endsWith(".xlsx") || lowerFileName.endsWith(".xls");
    }

    /**
     * 获取Excel列名（A, B, C, ..., AA, AB, ...）
     *
     * @param columnIndex 列索引（从0开始）
     * @return 列名
     */
    public static String getColumnName(int columnIndex) {
        StringBuilder columnName = new StringBuilder();

        while (columnIndex >= 0) {
            int remainder = columnIndex % 26;
            columnName.insert(0, (char) ('A' + remainder));
            columnIndex = (columnIndex / 26) - 1;
        }

        return columnName.toString();
    }
}