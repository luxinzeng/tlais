package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

public interface DeptService {
    /*
    * 查询所有的部门数据
    * */
    List<Dept> findAll();

    /*
     * 删除部门数据
     * */
    void deleteBydeptId(int id);

    /*
     * 添加部门数据
     * */
    void insertDeptId(Dept dept);
    /*
     * 查询部门数据
     * */
    Dept getById(int deptid);

    /*
     * 修改部门数据
     * */
    void updateById(Dept dept);
}
