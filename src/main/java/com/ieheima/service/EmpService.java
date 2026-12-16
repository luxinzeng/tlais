package com.ieheima.service;

import com.ieheima.pojo.Emp;
import com.ieheima.pojo.PageResult;

import java.util.List;

public interface EmpService {

//    List<Emp> findAll();

    /**
     * 分页查询
     * @param page 页码
     * @param pageSize 页面规模
     * @return
     */
    PageResult<Emp> page(Integer page, Integer pageSize);
}
