package com.itheima.service;

import com.itheima.pojo.EmpJobData;
import org.springframework.stereotype.Service;

/**
 * 图形化报表
 */
public interface ReportService {

    /**
     * 查询员工职位与人数数量
     * @return 数据报表实体类
     */
    EmpJobData getJobAndCount();
}
