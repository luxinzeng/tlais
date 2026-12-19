package com.itheima.service.impl;

import com.itheima.mapper.DeptMapper;
import com.itheima.pojo.Dept;
import com.itheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    /*
    *查询所有部门数据
    * */
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    /*
     *删除部门数据
     * */
    @Override
    public void deleteBydeptId(int id) {
        deptMapper.deleteBydeptId(id);
    }
    /*
     *添加部门数据
     * */
    @Override
    public void insertDeptId(Dept dept) {
        //补全基础属性
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insertDeptId(dept);
    }

    /*
     *查询单条部门数据
     * */
    @Override
    public Dept getById(int deptid) {
        return deptMapper.getById(deptid);
    }

    /*
     *修改单条部门数据
     * */
    @Override
    public void updateById(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateById(dept);
    }
}
