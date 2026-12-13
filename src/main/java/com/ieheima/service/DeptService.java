package com.ieheima.service;

import com.ieheima.pojo.Dept;

import java.util.List;

public interface DeptService {
    /*
    * 查询所有的部门数据
    * */
    List<Dept> findAll();

    /*
     * 删除部门数据
     * */
    void delete(int id);
}
