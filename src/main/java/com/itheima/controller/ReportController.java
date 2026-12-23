package com.itheima.controller;

import com.itheima.pojo.EmpJobData;
import com.itheima.pojo.Result;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 图形化报表
 */
@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 查询员工职位与人数数量
     */
    @GetMapping("/empJobData")
    public Result getJobAndCount(){
        log.info("查询员工职位与员工数量");
        EmpJobData empJobData = reportService.getJobAndCount();
        return Result.success(empJobData);
    }

    /**
     * 查询员工性别统计
     */
    @GetMapping("/empGenderData")
    public Result getGenderData(){
        log.info("统计员工性别");
        List<Map<String, Object>> genderList = reportService.getGenderData();
        return Result.success(genderList);
    }

}
