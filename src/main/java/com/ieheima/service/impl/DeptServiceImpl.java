package com.ieheima.service.impl;

import com.ieheima.mapper.DeptMapper;
import com.ieheima.pojo.Dept;
import com.ieheima.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public void delete(int id) {
        deptMapper.delete(id);
    }
}
