package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
//import com.itheima.mapper.ReportMapper;
import com.itheima.pojo.EmpJobData;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    /**
     * 查询员工职位与人数数量
     *
     * @return 数据报表实体类
     */
//    @Override
//    public EmpJobData getJobAndCount() {
//        //初始化对象
////        EmpJobData empJobData = new EmpJobData();
////        Map<String,Object> map = new HashMap<>();
//        //获取数据
//        List<Map<String,Object>> list = empMapper.countEmpJobData();
////        empJobData.setJobList(jobList);
//        //组装结果，并返回
//        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
//        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
//
////        List<Integer> empCount = reportMapper.getEmpCount();
////        empJobData.setDataList(empCount);
//        return new EmpJobData(jobList,dataList);
//    }

    /**
     * 新的查询员工职位与人数数量
     *
     * @return 数据报表实体类
     */
    @Override
    public List<EmpJobData> newGetJobAndCount() {

        //获取数据
        List<EmpJobData> list = empMapper.seleteJobData();

        return list;
    }


    /**
     * 统计员工性别数量
     *
     * @return
     */
    @Override
    public List<Map<String, Object>> getGenderData() {
        return empMapper.countEmpGenderData();
    }
}
