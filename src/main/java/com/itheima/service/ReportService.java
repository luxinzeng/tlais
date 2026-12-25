package com.itheima.service;

import com.itheima.pojo.EmpJobData;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 图形化报表
 */
public interface ReportService {

    /**
     * 查询员工职位与人数数量
     * @return 数据报表实体类
     */
//    EmpJobData getJobAndCount();

    /**
     * 统计员工性别数量
     * @return
     */
    List<Map<String, Object>> getGenderData();

    /**
     * 新的查询员工职位与人数数量
     *
     * @return 数据报表实体类
     */
    List<EmpJobData> newGetJobAndCount();
}
