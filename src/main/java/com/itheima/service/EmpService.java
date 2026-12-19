package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;

import java.time.LocalDate;

public interface EmpService {

//    List<Emp> findAll();

    /**
     * 分页查询
     * @param empQueryParam 为分页查询员工数据实体类
     * @return
     */
    PageResult<Emp> page(EmpQueryParam empQueryParam);
}
